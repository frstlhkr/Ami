# 6. Permissions, limites et notes de reconstruction

## 6.1 Permissions déclarées

| Permission | Pourquoi |
| --- | --- |
| `RECORD_AUDIO` | Écoute du mot-clé, reconnaissance vocale, mémos vocaux |
| `POST_NOTIFICATIONS` | Notifications de rappel, services de premier plan, statut (Android 13+) |
| `USE_EXACT_ALARM` | Alarmes exactes (applications de type réveil/rappels) |
| `SCHEDULE_EXACT_ALARM` (maxSdk 32) | Alarmes exactes avant Android 13 |
| `RECEIVE_BOOT_COMPLETED` | Ré-armement après redémarrage |
| `USE_FULL_SCREEN_INTENT` | Écrans plein écran d'alerte et d'appel sur écran verrouillé |
| `VIBRATE` | Vibration à l'activation et pour les appels |
| `WAKE_LOCK` | Maintien de l'écoute en arrière-plan (`Ami:WakeWord`) et lectures |
| `FOREGROUND_SERVICE` + `FOREGROUND_SERVICE_MEDIA_PLAYBACK` + `FOREGROUND_SERVICE_MICROPHONE` | Services `SpeakService` et `WakeWordService` |
| `INTERNET` | Uniquement pour télécharger les modèles Vosk (optionnel) |

Requêtes de visibilité (`<queries>`) : `android.intent.action.TTS_SERVICE`, `android.speech.RecognitionService`.

Aucune permission de localisation, contacts, stockage large ou compte ; l'accès aux fichiers pour l'import/export passe par le Storage Access Framework (le choix de l'utilisateur).

## 6.2 Vie privée

- Fonctionnement **hors ligne** ; rappels stockés uniquement sur l'appareil ; enregistrements vocaux non conservés (sauf le mémo volontaire) et jamais envoyés ; pas de compte ni de clé API.
- Seul accès réseau : téléchargement des modèles Vosk sur demande explicite (`alphacephei.com`). Le reconnaisseur Android système peut, selon l'appareil, utiliser le réseau ; l'application affiche un avertissement dans ce cas.
- Sauvegarde Android (`allowBackup=true`) : les modèles Vosk (`filesDir/vosk/`) sont exclus des sauvegardes cloud et des transferts d'appareil ; le reste (base `ami.db`, préférences, mémos) peut être sauvegardé par Android selon les réglages système (`data_extraction_rules.xml` : sauvegarde cloud conditionnée au chiffrement de l'appareil).

## 6.3 Limites fonctionnelles documentées dans l'application

- Android et les surcouches constructeur peuvent retarder ou arrêter les applications en arrière-plan ; Ami ré-arme les alarmes au démarrage, après mise à jour, changement d'heure et à chaque lancement, mais la livraison ne peut être garantie dans toutes les configurations.
- Sans accès aux alarmes exactes, les rappels peuvent avoir quelques minutes de retard.
- Un **arrêt forcé** d'Ami annule toutes les alarmes jusqu'à la prochaine ouverture.
- L'activation en arrière-plan exige un modèle hors ligne, une notification permanente, et doit être démarrée application ouverte ; après un redémarrage, une notification propose de la reprendre en un tap.
- La compréhension du langage est **à base de règles** (pas de modèle génératif) : les formulations très libres, changements de sujet ou phrases multi-intentions ne sont pas compris ; les langues supportées sont seulement EN/FR/AR ; la qualité dépend du modèle de reconnaissance (surtout pour l'arabe dialectal).

## 6.4 Ce qui n'a pas pu être complètement récupéré

L'APK a été décompilé avec **jadx 1.5.1**. Les paquets applicatifs de `reference/decompiled/` sont une sortie brute, avec :

- Des **identifiants obfusqués par R8** (`C1304c`, `EnumC1367c`, `f11530a`…) et des paquets mélangeant code applicatif et bibliothèques fusionnées (`r2.F` contient aussi des helpers Compose, `U.g` contient le DDL Room et d'autres callbacks, `O3.b` contient les raccourcis, la base, etc.).
- **Méthodes non décompilées** (`Method dump skipped`, `UnsupportedOperationException("Method decompiled not: …")`) dans 17 fichiers applicatifs :

  `com/ami/assistant/voice/WakeWordService.java`, `o2/f.java`, `p2/p.java`, `r2/C1304c.java`, `r2/F.java`, `r2/p.java`, `r2/w.java`, `r2/G.java`, `s2/r.java`, `u2/c0.java`, `u2/C1434o.java`, `v2/C1507z.java`, `v2/C1502u.java`, `w2/C1623s0.java`, `y2/J.java`, `y2/L.java`, `n2/C1115c.java`.

  Sont notamment concernées les méthodes centrales du dépôt (`s2.r.b`, `e`, `f`, `g`, `h`, `k`, `m`, `n`, `o`, `p`, `q` : déclenchement, snooze, reprise, ré-armement, insertion de sauvegarde…), la construction de certaines notifications (`r2.C1304c.b/c`), la lecture des réglages (`p2.p`) et les valeurs par défaut (`n2.C1114b`), le démarrage/arrêt fin du service d'écoute (`WakeWordService`), etc.
- Le comportement de ces méthodes est **déduit** des appels, des chaînes, des constantes (Ids, actions, canaux) et des méthodes voisines décompilées. Les documents signalent ces déductions ; pour lever un doute, il faudrait lire le bytecode (smali) ou tester l'APK d'origine sur un appareil.
- Le **nom du fichier DataStore** et les **valeurs par défaut exactes de tous les réglages** n'ont pas été confirmés (méthodes non décompilées).

Le fichier `reference/decompiled-full.zip` contient l'arbre jadx complet (4666 fichiers, y compris les bibliothèques) pour retrouver les classes utilitaires mélangées.

## 6.5 Reconstruction : contraintes de build

### Versions et configuration d'origine (déduites des métadonnées de l'APK)

| Élément | Valeur |
| --- | --- |
| Gradle | 8.9 |
| Plugin Kotlin Android | 2.0.20 |
| AGP | 8.6.1 |
| Java | 17 |
| minSdk / targetSdk / compileSdk | 26 / 35 / 35 |
| Compose BOM (approx.) | ui/foundation/animation/runtime 1.7.3, material3 1.3.0 |
| Navigation Compose | 2.8.2 |
| Lifecycle | 2.8.6 |
| Activity Compose | 1.9.2 |
| Room | 2.6.1 |
| DataStore | 1.1.1 |
| Core KTX / AppCompat | 1.13.1 / 1.7.0 |
| Material (Views) | 1.12.0 |
| DocumentFile | 1.0.0 |
| Coroutines | 1.8.1 |
| kotlinx.serialization | présent (version non lisible dans les métadonnées) |
| Vosk / JNA / Okio | présents (versions non lisibles) |

### Signature

La clé de signature d'origine n'est **pas** dans l'APK. Conséquences :

- impossible de livrer une mise à jour installable **par-dessus** l'application existante avec le même `applicationId` `com.ami.assistant` sans cette clé ;
- options : (a) conserver le même `applicationId` et accepter une réinstallation (désinstallation de l'ancienne version, perte des données sauf export JSON préalable) ; (b) utiliser un nouvel `applicationId` (ex. `com.ami.assistant.dev` ou un nouveau nom) pour coexister ; (c) si l'utilisateur possède encore le keystore d'origine quelque part, l'utiliser.
- Pour la publication : créer un keystore de release dédié, ne jamais le committer, et préférer Play App Signing si distribution sur le Play Store.

### Ce qu'il faudra refaire dans un projet propre

1. **Squelette Gradle** (wrapper, `settings.gradle.kts`, `app/build.gradle.kts`, manifeste, thème, ressources) avec les versions ci-dessus ou plus récentes.
2. **Ressources** : reprendre `reference/resources/` (chaînes, couleurs, icônes vectorielles, règles de sauvegarde, `locales_config.xml`). Les chaînes de `design/app_strings.json` servent de référence pour les traductions ; vérifier les guillemets/échappements des textes multi-lignes (`privacy_statement`, `limitations_text`).
3. **Couche données** : entités Room + DAO (DDL de la section 2), `DataStore` de préférences, DTO de sauvegarde.
4. **Domaine** : calcul d'occurrences, planificateur d'alarmes, formateur de messages, parseurs EN/FR/AR, machine à états de conversation.
5. **Système** : receivers, activités plein écran, services de premier plan, canaux de notification.
6. **Voix** : intégration Vosk + JNA, modèles, TTS, mémo.
7. **UI Compose** : 4 onglets + réglages + écrans d'appel/alerte.
8. **Tests** : parseurs (priorité), occurrences (DST, mois courts, années bissextiles), sauvegarde, planification.

### Pièges connus

- Le code obfusqué n'est **pas compilable** : ne pas essayer de l'utiliser comme source ; s'en servir comme spécification.
- Les activités plein écran et services doivent respecter les restrictions Android 14/15 (types de FGS, `foregroundServiceType`, `canUseFullScreenIntent`, `canScheduleExactAlarms`).
- Les alarmes exactes (`USE_EXACT_ALARM`) sont réservées par Google Play aux applications dont la fonction principale est l'alarme/le minuteur/le calendrier ; un usage « rappels » peut nécessiter une justification ou `SCHEDULE_EXACT_ALARM` avec demande à l'utilisateur.
- La compatibilité constructeur (Xiaomi, Samsung, Huawei, OPPO, vivo) reste une source majeure de rappels manqués, même avec un code propre.
