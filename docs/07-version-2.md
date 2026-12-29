# Ami 2.0.0 — réveil vocal corrigé et refonte ergonomique

Version : `2.0.0` (versionCode 3), même `applicationId` `com.ami.assistant`.
⚠️ Signée avec une **nouvelle clé** : désinstallez l'ancienne version (ou exportez vos rappels en JSON depuis les réglages, puis importez-les). La clé de release est conservée dans les secrets GitHub du dépôt (`AMI_KEYSTORE_*`) et dans `~/ami-release.jks` sur la machine de développement — ne la committez jamais.

## Le problème du réveil (« Salut Ami » ne répondait pas)

Dans la 1.x, quatre défauts se combinaient :

1. **Modèle Vosk obligatoire** (40 à 318 Mo à télécharger) : sans modèle installé pour la langue, l'écoute ne pouvait tout simplement pas fonctionner — sans que l'utilisateur comprenne pourquoi.
2. **Reconnaisseur arrêté au premier silence** : après un résultat ou une erreur, l'écoute ne redémarrait pas de façon fiable.
3. **Correspondance exacte de la phrase** : « salue ami » ou « salut amie » (une erreur de transcription banale) ne réveillait pas l'app.
4. **Microphone gardé par le service d'écoute** au moment où l'écran principal lançait sa propre reconnaissance : les deux se disputaient le micro et la commande était perdue. En prime, après un redémarrage de l'appareil, l'écoute ne reprenait pas seule (simple notification).

## Corrections en 2.0

- **Plus de téléchargement de modèle** : l'écoute utilise la reconnaissance **sur l'appareil** d'Android (`createOnDeviceSpeechRecognizer`, API 31+) quand elle est disponible, sinon le reconnaisseur système — en boucle continue.
- **Redémarrage automatique** du reconnaisseur après chaque résultat, fin de parole ou erreur (avec garde anti-boucle).
- **Correspondance tolérante** (`WakeMatcher`) : phrase exacte, fenêtre floue (distance d'édition par mot), ou le mot « ami » seul. Le reste de la phrase (« … rappelle-moi demain à 8 h ») est transmis à l'écran principal et exécuté immédiatement.
- **Micro libéré avant la commande** : le service détruit son reconnaisseur et se stoppe *avant* d'ouvrir l'app en mode écoute.
- **Reprise après redémarrage** : `BootReceiver` ré-arme les alarmes et relance l'écoute si elle est activée ; si Android refuse un service micro depuis l'arrière-plan, une notification « touchez pour réactiver » s'affiche au lieu d'un échec silencieux. Au lancement de l'app, l'écoute est (re)démarrée depuis le premier plan, voie toujours permise.
- **État toujours visible** : pastille « Écoute active » dans la barre supérieure, carte d'état sur l'accueil, ligne de diagnostic dédiée dans les réglages (micro, alarmes exactes, plein écran, batterie, reconnaissance sur l'appareil), chacun avec un raccourci vers le bon réglage Android.
- **Autres voies de réveil** qui fonctionnent même si le constructeur tue le service : tuile de réglages rapides « Parler à Ami », actions de la notification d'écoute, assistant système par défaut, saisie clavier.

## Design repensé (« hyper organisé »)

- **Système visuel unique** : Material 3, sarcelle `#00897B` + corail, cartes arrondies (24–28 dp), dégradé sur la carte héros, thème clair/sombre/système + couleurs dynamiques.
- **Accueil** : salutation, carte « Prochain rappel », carte d'état de l'écoute, conversation, gros bouton micro animé, puces de création rapide (`+10 min`, `+30 min`, `+1 h`, `Ce soir 20 h`, `Demain 8 h`) qui remplissent la saisie, saisie clavier toujours disponible.
- **Rappels** : recherche, filtres (Tous / Aujourd'hui / Récurrents / À traiter), section « À traiter », cartes avec heure, récurrence, mode de livraison, actions terminer/snooze/modifier/supprimer, bouton + avec éditeur complet (date/heure par sélecteurs, récurrence, livraison).
- **Historique** : événements lisibles avec icône et couleur par résultat, vidage confirmé.
- **Réglages regroupés** en cartes : Écoute en arrière-plan, Voix/langue/livraison, Apparence, Diagnostic et fiabilité, Données et confidentialité (export/import JSON compatible v1, suppression totale).

## Architecture du nouveau code

```
app/src/main/java/com/ami/assistant/
  AmiApp.kt                  # point d'entrée, conteneur de services
  data/                      # Room (reminders, history), réglages, dépôt, sauvegarde JSON
  domain/                    # Kotlin pur testé : occurrences (DST…), parseurs FR/EN,
                             #   correspondance du mot-clé, formatage des messages
  system/                    # AlarmScheduler, notifications + canaux, receivers
                             #   (alarme, actions, boot)
  voice/                     # WakeWordService (service micro corrigé), TtsManager
  ui/                        # Compose : MainActivity/ViewModel, écrans, AlertActivity (voix/appel), tuile
app/src/test/                # tests JVM : parseurs, mot-clé, occurrences
.github/workflows/build.yml  # CI : tests + APK release signée (+ Release GitHub sur tag)
```

Dépendances resserrées : Compose 1.7.3 / Material 3 1.3.0, Room 2.6.1, coroutines 1.8.1. Pas de Hilt, pas de navigation library, pas de Vosk/JNA (APK bien plus léger, aucun téléchargement de modèle).

## Compilation

Via GitHub Actions (`.github/workflows/build.yml`) : `./gradlew testDebugUnitTest assembleRelease`, APK publié en artefact à chaque push sur `main`, et en **Release GitHub** (avec l'APK en pièce jointe) à chaque tag `v*`.

En local (machine x86_64 ou CI) : JDK 17 + SDK Android 35, mêmes commandes. La signature release utilise les variables d'environnement `AMI_KEYSTORE_BASE64`, `AMI_KEYSTORE_PASSWORD`, `AMI_KEY_ALIAS`, `AMI_KEY_PASSWORD` définies comme secrets GitHub.

## Limites restantes (assumées)

- L'écoute en arrière-plan dépend du moteur de reconnaissance sur l'appareil du téléphone ; sur certains appareils anciens ou très bridés, elle peut être absente — l'app le détecte et propose les autres voies de réveil.
- Les constructeurs agressifs (Xiaomi, Huawei, OPPO…) peuvent toujours tuer le service malgré tout : le diagnostic des réglages guide l'utilisateur vers l'exemption de batterie.
- Le parseur FR/EN de la 2.0 couvre les formulations principales ; l'arabe, présent en 1.x, n'est pas repris dans cette première refonte (à ré-ajouter dans `domain/` — les structures sont prévues pour).
