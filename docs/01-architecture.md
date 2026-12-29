# 1. Architecture générale

## Identité de l'application

| Champ | Valeur |
| --- | --- |
| Nom | Ami (`app_name` = Ami / آمي) |
| Package | `com.ami.assistant` |
| Version | 1.1.0 (versionCode 2) |
| Application | `com.ami.assistant.AmiApp` |
| minSdk / targetSdk / compileSdk | 26 / 35 / 35 (Android 8 → 15) |
| Langues | anglais (défaut), français, arabe ; `locales_config.xml` |
| Thème | `Theme.Ami`, parent `Theme.Material3.DayNight.NoActionBar` |
| Couleurs de marque | `ami_teal = #FF00897B`, `ami_background = #FFF7FAF9` |
| ABIs natifs | arm64-v8a, armeabi-v7a, x86, x86_64 |

## Stack technique (versions relevées dans l'APK)

- **Kotlin 2.0.20**, Gradle 8.9, AGP 8.6.1, Java 17.
- **Jetpack Compose** 1.7.3 (ui, foundation, animation, runtime), **Material 3** 1.3.0, `material-icons-extended`, navigation-compose 2.8.2, activity-compose 1.9.2, lifecycle 2.8.6.
- **Room** 2.6.1 (runtime/ktx), SQLite framework 2.4.0.
- **DataStore Preferences** 1.1.1.
- **Coroutines** 1.8.1.
- **kotlinx.serialization** (JSON, généré/obfusqué) pour les sauvegardes.
- **Okio** (I/O).
- **Vosk** (reconnaissance hors ligne) + **JNA** (`libvosk.so`, `libjnidispatch.so`).
- AppCompat 1.7.0 (locales par app), Material Views 1.12.0 (quelques composants), DocumentFile 1.0.0 (sélecteur de fichiers pour import/export).
- **Injection de dépendances manuelle** : un composant racine `n2.C1115c` construit dans `AmiApp` expose les singletons (base, réglages, dépôt, moteurs) sous forme de `StateFlow`/deferred ; pas de Dagger/Hilt visible dans les métadonnées de versions.

## Couches

```
┌────────────────────────────────────────────────────────────────────┐
│ UI Compose (w2.*)  +  ViewModels (v2.*)  +  MainActivity / Tile   │
└───────────────▲──────────────────────────────────────┬─────────────┘
                │ StateFlow / events                   │ intents, actions
┌───────────────┴──────────────────────────────────────▼─────────────┐
│ Domaine : parseurs NL (u2.*), messages (u2.O), rappels (p2.e),     │
│            règles d'occurrence (r2.F.y/r/w), sauvegarde (q2.*)     │
└───────────────▲──────────────────────────────────────┬─────────────┘
                │                                      │
┌───────────────┴──────────────┐   ┌───────────────────▼─────────────┐
│ Données : Room (AmiDatabase, │   │ Système : AlarmManager (o2.c),  │
│   DAO, U/g), DataStore (p2.m)│   │ notifications (r2.C1304c),      │
│   Réglages (p2.b/p/o), backup│   │ receivers (o2.a/e/f), services  │
└──────────────────────────────┘   │ (SpeakService, WakeWordService) │
                                   └─────────────────────────────────┘
```

### Couches en termes de paquets décompilés

Les noms de paquets sont ceux de jadx après R8 ; R8 a fusionné des classes sans rapport dans les mêmes paquets. Les paquets utiles :

| Paquet | Rôle principal |
| --- | --- |
| `com.ami.assistant` | `AmiApp`, composants Android (`ui`, `alarm`, `delivery`, `voice`, `data.backup`, `data.local`) |
| `t2` | Énumérations métier : `EnumC1365a` (mode de livraison), `EnumC1366b` (résultat d'historique), `EnumC1367c` (langue), `EnumC1370f` (récurrence), `EnumC1371g` (statut) |
| `p2` | Modèles : `e` (rappel), `b` (réglages), `m` (clés DataStore), `o`/`p` (lecture/écriture des réglages), `d` (moteur de reconnaissance), `r` (thème), `s` (style de message), `Z` (langue de réponse), `C1225a` (historique) |
| `U` (entièrement obfusqué) | DAO Room et schéma (`U/g` pour le DDL) |
| `s2` | Dépôt `s2.r` : création/modification, alarmes, déclenchement, snooze, reprise, insertion de sauvegarde, ré-armement |
| `o2` | Couche système : `c` (AlarmManager), `a` (réception FIRE), `e` (actions de notification), `f` (événements système) |
| `r2` | Notifications et livraison (`C1304c`), textes de messages (`AbstractC1305d`/`O`), composants d'UI déjà dans `w2`, helpers date/heure (`F`), activités plein écran (callbacks `m`, `q`, `C1306e`) |
| `y2` | Voix : `WakeWordService` (via `com.ami.assistant.voice`), Vosk (`AbstractC1750p`, `C1753t`, `Q`, `P`), TTS (`J`), reconnaissance système (`C1734A`), enregistreur de mémo (`M`) |
| `u2` | Compréhension du langage : `L` (interface), `K` (français), `J` (anglais), `C1423d` (arabe), `O` (style des messages), `f0` (mot-clé), `T`/`U`/`d0` (brouillon, instantané, entrée d'analyse) |
| `v2` | ViewModels et logique d'écran (`q0` principal, `i0`/`k0` export/import, `a0` rapports d'erreur, `C1492j`/`C1495m` orchestration de l'assistant) |
| `w2` | Écrans Compose : accueil, rappels, historique, réglages, dialogues, écran d'appel |
| `q2` | Sauvegarde JSON (`C1234a`, `BackupFile`, `BackupReminder`) |
| `n2` | Composant d'injection racine `C1115c` et initialisation |

> Les paquets `O3`, `U`, `r2`, `S`, `v3`, `n3`, `m3`, `D3`, `y3`, etc. contiennent également du code de bibliothèques (Compose, OkHttp/Okio, Material, kotlinx) fusionné par R8.

## Composants Android déclarés

| Composant | Type | Rôle |
| --- | --- | --- |
| `ui.MainActivity` | Activity (exportée, `singleTask`, `adjustResize`) | Point d'entrée principal ; filtres MAIN/LAUNCHER, `VOICE_COMMAND`, `ASSIST`, actions `com.ami.assistant.action.TALK` et `…MEMO` ; extras `route`, `resume_listening` |
| `ui.AmiTileService` | Service (tuile de réglages rapides) | Ouvre `MainActivity` avec l'action `TALK` |
| `delivery.ReminderAlertActivity` | Activity (non exportée, `singleTop`, `showWhenLocked`, `turnScreenOn`, `excludeFromRecents`, tâche `…alert`) | Écran plein écran d'alerte avec message et lecture vocale éventuelle ; extras `id`, `msg`, `lang`, `speak` |
| `delivery.ReminderCallActivity` | Activity (idem, tâche `…call`) | Écran de faux appel ; extras `id`, `msg`, `lang`, `answer` |
| `alarm.AlarmReceiver` | Receiver (non exporté) | Reçoit `com.ami.assistant.action.FIRE` (extras `id`, `kind`, `at`) |
| `alarm.ReminderActionReceiver` | Receiver (non exporté) | Actions des notifications/appels : `DONE`, `SNOOZE`, `DISMISS`, `CANCEL`, `TALK`, etc. ; extras `id`, `minutes` |
| `alarm.SystemEventReceiver` | Receiver (exporté) | Boot, mise à jour de paquet, changement d'heure/fuseau, permission d'alarme exacte |
| `delivery.SpeakService` | Service premier plan `mediaPlayback` (id 9002) | Synthèse vocale ou lecture d'un fichier audio ; extras `id`, `text`, `lang`, `audio` ; action `STOP_SPEAKING` |
| `voice.WakeWordService` | Service premier plan `microphone` (id 9001) | Écoute du mot-clé avec Vosk ; action `STOP_WAKE` ; wake lock `Ami:WakeWord` |

Services et receivers applicatifs sont `exported=false`, sauf `SystemEventReceiver` (nécessaire aux broadcasts système).

## Flux principaux

### Créer un rappel
1. L'utilisateur parle (bouton micro, mot-clé, tuile, raccourci, assistant système) ou tape une phrase.
2. Le ViewModel principal transcrit (si voix) puis choisit le parseur selon la langue de reconnaissance (`u2.K` / `u2.J` / `u2.C1423d`).
3. Le parseur produit un `ReminderDraft` (`u2.T`), éventuellement incomplet (date/heure manquante) ; l'assistant pose des questions ou applique les réglages (périodes par défaut, mode de livraison par défaut, confirmation systématique).
4. À la confirmation, le dépôt `s2.r` insère le rappel en base, calcule l'occurrence suivante (`r2.F.y`), arme l'alarme (`o2.c`) et journalise `RESCHEDULED`/création.

### Déclencher un rappel
1. `AlarmManager` envoie `FIRE` à `AlarmReceiver` (type `MAIN` ou `SNOOZE`).
2. `o2.a` appelle le dépôt : chargement du rappel, marquage `FIRED` (ou calcul de l'occurrence suivante et ré-armement pour une récurrence), mise à jour `lastFiredAt`, insertion d'historique `DELIVERED`/`MISSED`.
3. Selon `deliveryMode` : notification (+ plein écran si autorisé), activité d'alerte avec TTS, ou activité d'appel avec TTS.
4. Les actions utilisateur (Terminé, Snooze, Ignorer) passent par `ReminderActionReceiver` et mettent à jour statut, `snoozeUntil`/`snoozeCount`, historique.

### Parcours des données
- **Room** (`ami.db`) : source de vérité des rappels et de l'historique.
- **DataStore Preferences** : tous les réglages (clés listées dans `docs/02`).
- **Fichiers** : `filesDir/vosk/<lang>` (modèles), `filesDir/memos/memo-<uuid>.m4a`, `filesDir/last_crash.txt` et `last_error.txt`.

## Journalisation et robustesse

- `AmiApp` installe un `UncaughtExceptionHandler` qui écrit `last_crash.txt` puis délègue au handler système.
- `last_error.txt` conserve la dernière erreur applicative.
- Les journaux peuvent être partagés via un rapport texte (suppression des fichiers après envoi).
