# 4. Voix et compréhension du langage

Tout est **local** : aucune requête réseau pour comprendre une phrase ou synthétiser la voix. Le seul accès réseau optionnel est le téléchargement des modèles Vosk depuis `alphacephei.com`.

## 4.1 Pipeline vocal

```
Micro / clavier
   │
   ├─ Écoute en arrière-plan : WakeWordService (Vosk, phrase de réveil)
   │        └─ phrase détectée → bip/vibration → ouvre MainActivity (action TALK)
   │
   ├─ Bouton micro / tuile / raccourci / assistant système
   │        └─ moteur de reconnaissance (AUTO / VOSK / SYSTEM / DIALOG)
   │
   ▼
Texte reconnu (ou saisi)
   │
   ▼
Parseur de langue (u2.K français / u2.J anglais / u2.C1423d arabe)
   │  → brouillon / intention / état de conversation
   ▼
Réponse : TTS (y2.J) et/ou mise à jour des rappels, puis retour à l'écoute
```

## 4.2 Activation par mot-clé (`WakeWordService`)

- Service de premier plan de type `microphone`, id de notification **9001**, canal `listening_v1` (muet, sans badge).
- Wake lock `Ami:WakeWord`.
- Utilise **Vosk** avec le modèle de la langue de reconnaissance installé ; sans modèle, l'écoute en arrière-plan ne peut pas fonctionner.
- À la détection de la phrase d'activation (comparaison floue, `u2.f0.a(phrase, entendu)` pour tolérer les erreurs de transcription), l'application :
  1. émet un bip (`ToneGenerator`, ton 25, ~180 ms) et une courte vibration si `activation_sound` est actif ;
  2. met en pause la parole en cours ;
  3. ouvre `MainActivity` avec l'action `com.ami.assistant.action.TALK`.
- Phrases par défaut : `hey ami` (EN), `salut ami` (FR), `يا صديقي` (AR) ; phrase personnalisable dans les réglages (avec test/enregistrement).
- Action de contrôle : `com.ami.assistant.action.STOP_WAKE`.
- **Limites connues** (documentées dans l'app) : nécessite un modèle hors ligne et une notification permanente ; doit être démarrée application ouverte ; après un redémarrage, une notification `status_v1` invite à la reprendre en un tap (`resume_listening`). Certains constructeurs tuent les services d'écoute (voir conseils batterie).

## 4.3 Moteurs de reconnaissance (`p2.d`)

| Moteur | Comportement |
| --- | --- |
| `AUTO` (défaut) | Vosk si le modèle de la langue est installé, sinon reconnaissance Android (en privilégiant le mode hors ligne si disponible), sinon repli |
| `VOSK` | Vosk uniquement (nécessite le modèle) |
| `SYSTEM` | `SpeechRecognizer` Android ; l'app prévient si le moteur peut utiliser le réseau (reconnaissance hors ligne indisponible) |
| `DIALOG` | Saisie vocale via le clavier/dialogue système (Intent de reconnaissance vocale) ; boîte de dialogue d'information en cas d'échec |

L'écoute ponctuelle (bouton micro) est pilotée par les ViewModels (`v2`) autour d'une abstraction de reconnaissance ; Vosk et le reconnaisseur système sont dans `y2` (`Q`, `P`, `C1734A`). En cas d'échec de reconnaissance, un message et un moyen de réessayer ou de saisir au clavier sont proposés.

## 4.4 Modèles Vosk hors ligne (`y2.AbstractC1750p`)

| Langue | Identifiant modèle | Taille | Description | `supportsGrammar` |
| --- | --- | --- | --- | --- |
| EN | `vosk-model-small-en-us-0.15` | 40 Mo | English (US), small | oui |
| FR | `vosk-model-small-fr-0.22` | 41 Mo | French, small | oui |
| AR | `vosk-model-small-ar-tn-0.1-linto` | 158 Mo | Arabe – dialecte tunisien/maghrébin | non |
| AR | `vosk-model-ar-mgb2-0.4` | 318 Mo | Arabe standard moderne (MGB-2), large | non |

- URL de téléchargement : `https://alphacephei.com/vosk/models/<id>.zip` (licence Apache 2.0, affichée à l'utilisateur).
- **Consentement** (`model_consent`) demandé avant le premier téléchargement (dialogue `download_consent_title`/`download_consent_text`).
- **Installation** : décompression dans un dossier `.staging`, vérification anti-« zip slip » (aucune entrée hors du dossier cible), contrôle de la structure (`am/` ou `conf/` et `final.mdl` : `C1753t.g`), puis renommage vers `filesDir/vosk/<lang>`. En cas d'échec, message d'erreur.
- **Import manuel** : l'utilisateur peut choisir un ZIP de modèle Vosk (mêmes contrôles).
- **Suppression** : retire le dossier du modèle (via un dossier `.staging` puis suppression).
- La langue arabe propose deux modèles (petit maghrébin ou grand arabe standard) ; un seul est installé dans `filesDir/vosk/ar` à la fois.

## 4.5 Synthèse vocale (TTS)

- Moteur Android `TextToSpeech` encapsulé dans `y2.J` ; voix sélectionnables par langue (`tts_voice_en/fr/ar`), en filtrant les voix hors ligne installées.
- Réglages : débit (`speech_rate`), volume (`spoken_volume`), flux audio (`speech_stream` : alarme, média, notification), respect du mode silencieux (`respect_silent`), répétition (`spoken_repeat`), confirmations vocales (`spoken_confirmations`), test de voix depuis les réglages.
- Diagnostic : vérifie la disponibilité de la langue TTS.
- La lecture des annonces de rappel passe par `SpeakService` (premier plan `mediaPlayback`, id 9002, canal `speaking_v1`) ; la lecture d'un mémo audio remplace le TTS.

## 4.6 Mémo vocal (`y2.M`, écrans `memo`)

1. Mode mémo vocal (`voice_memo_mode`) : l'utilisateur enregistre un message parlé ; enregistrement `MediaRecorder` (AAC/MPEG_4, mono, 44,1 kHz, 96 kb/s) dans `filesDir/memos/memo-<uuid>.m4a`.
2. Arrêt automatique après ~2 s de silence si `memo_auto_stop` est actif, ou arrêt manuel. Erreurs gérées : micro indisponible, enregistrement trop court, erreur d'écriture.
3. Options : réécouter, recommencer, sauvegarder ; introduction vocale amicale optionnelle (`memo_intro`) ; choix du moment (« quand ») et de l'heure via l'assistant.
4. Le rappel créé stocke `audioPath`. Au déclenchement, `SpeakService` joue le fichier après l'éventuelle phrase d'introduction.

## 4.7 Compréhension du langage naturel

### Architecture

- Interface commune `u2.L` (langue) avec trois implémentations : **français** `u2.K`, **anglais** `u2.J`, **arabe** `u2.C1423d`. Chaque parseur combine :
  - normalisation du texte (`u2.a0` : minuscules, ponctuation, chiffres arabes-alignés, espaces, diacritiques arabes) ;
  - expressions régulières par intention (lists `C1420a` pour les motifs, `C1421b`/`C1422c` pour les récurrences) ;
  - extraction de dates/heures relatives et absolues (`java.time`) ;
  - helpers (`u2.N`, `u2.I`, `u2.e0`, `u2.b0`, etc.) et structures `T` (brouillon de rappel), `U` (instantané d'un rappel existant), `d0` (entrée d'analyse : texte, date/heure, jour, période vague, récurrence…), `H` (période vague), `M`/`X`/`P`/`C1430k`… (résultats d'analyse).
- L'orchestrateur (`v2.C1492j`, `v2.C1495m`, `v2.q0`) applique le résultat : créer, demander une précision, confirmer, annuler, déplacer, lister, snooze.

### États de conversation (`u2.InterfaceC1443y`)

| État | Classe | Signification |
| --- | --- | --- |
| `Idle` | `C1442x` | Rien en attente |
| `AwaitTask` | `C1440v` | L'heure a été comprise, il manque la tâche |
| `AwaitTime` | `C1441w` | La tâche a été comprise, il manque le moment |
| `AwaitConfirm` | `r` | Brouillon complet en attente de confirmation (oui/non) avec mode de livraison |
| `AwaitDelivery` | `C1437s` | Demande du mode de livraison (`ask_delivery`) |
| `AwaitMoveConfirm` | `C1438t` | Confirmation d'un déplacement (`target`, `newAt`, `lang`) |
| `AwaitMoveTime` | `C1439u` | Déplacement : il manque la nouvelle heure |
| (mémo) | — | Étapes propres au mémo vocal (enregistrement, quand/heure) |

Le brouillon en attente est conservé le temps de la conversation ; `always_confirm` force la confirmation même quand tout est explicite.

### Intentions reconnues

1. **Créer** un rappel (texte + moment + récurrence + mode de livraison éventuels).
2. **Confirmer** (oui, ok, d'accord, ouvre/valide…) ou **refuser/annuler** un brouillon en attente.
3. **Annuler le dernier rappel** actif (« annule mon dernier rappel », …).
4. **Reporter / déplacer** un rappel (cible le dernier ou un rappel désigné ; demande la nouvelle heure si absente).
5. **Lister** les rappels (« quels sont mes rappels », « liste mes rappels », …).
6. **Snooze** d'un rappel livré (« snooze », « dans 10 minutes », « rappelle-moi dans 5 minutes » selon le contexte) — expressions dédiées par langue.
7. **Mode de livraison** : « par appel », « dis-le-moi », « en notification », « appelle-moi », … (`u2.O`/parseurs), ou question `ask_delivery`.

### Capacités par langue

**Français (`u2.K`)**
- Jours de la semaine, mois ; nombres en lettres 0–60 ; chiffres.
- Relatifs : `dans N minutes/heures/jours/semaines/mois/ans`, `d'ici …`, `après-demain`, `demain`, `aujourd'hui`, `ce matin`, `cet après-midi`, `ce soir`, `cette nuit`.
- Dates : `le 1er janvier`, `12/03`, jour de semaine (prochain implicite), année optionnelle.
- Heures : `à 14h30`, `14h`, `14:30`, `midi`, `minuit`, heure nue, périodes vagues (`ce matin`, `ce soir`…) avec heures par défaut (`use_default_period_times` / `morning_time`…).
- Récurrences : `tous les N jours/semaines/mois/ans`, `tous les lundis…`, `le week-end`, `le N de chaque mois`, `tous les matins/soirs`, `chaque jour/semaine/mois/année`.
- Nettoyage des préfixes/suffixes (« rappelle-moi de », « peux-tu me rappeler de », politesses finales…) pour isoler la tâche ; verbes pour l'insertion de « à/de » dans les messages.
- Détection de doublons, refus des moments passés (proposition du lendemain pour une heure seule déjà passée, par ex.).

**Anglais (`u2.J`, `u2.C1420a`)**
- Mêmes familles : relatifs (`in N minutes/hours/days/weeks/months/years`, `tomorrow`, `tonight`, `this morning/afternoon/evening/night`, `day after tomorrow`), dates, heures (`at 6 pm`, `18:30`, `6pm`, `noon`, `midnight`), récurrences (`every day`, `every N days/weeks/months/years`, `every Monday`, `weekends`, `on the Nth of every month`), modes de livraison (`call me`, `say it`, `notify me`…).
- Expressions de confirmation/refus, annulation du dernier, liste, déplacement, snooze.

**Arabe (`u2.C1423d`)**
- Noms de mois dialectaux, chiffres arabo-indiens (`٠١٢٣٤٥٦٧٨٩`) normalisés, relatifs et heures, récurrences, confirmation/refus, annulation/liste/déplacement/snooze, formules de livraison.
- Deux modèles de reconnaissance (maghrébin / arabe standard) selon la prononciation attendue.

### Robustesse du parsing

- Entrées ambiguës → question de précision (`AwaitTask`/`AwaitTime`) plutôt qu'invention.
- Heures/dates passées → rejet avec message ou report au prochain jour valide.
- Doublons → avertissement/confirmation.
- Les parseurs sont **purs** (texte + date de référence → structures) et constituent la partie la plus testable et la plus critique du projet ; leur réécriture doit être couverte par des tests unitaires exhaustifs (phrases réelles en EN/FR/AR, y compris variantes dialectales et fautes de transcription).
