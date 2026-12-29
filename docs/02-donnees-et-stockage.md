# 2. Données et stockage

## 2.1 Base Room `ami.db`

Base SQLite gérée par Room (version de schéma déduite du hash d'identité `fd656031d40a3cd7b460ba4377e2ce7f` ; aucune migration déclarée dans l'APK : la base est créée directement dans sa forme actuelle). Le DDL exact se trouve dans `U/g.java` (méthode statique `H`), la classe `p2.e` étant l'entité `reminders`, `p2.C1225a` l'entité `history`.

### Table `reminders`

```sql
CREATE TABLE IF NOT EXISTS `reminders` (
  `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
  `text` TEXT NOT NULL,
  `triggerAt` INTEGER NOT NULL,
  `localDate` TEXT NOT NULL,
  `localTime` TEXT NOT NULL,
  `zoneId` TEXT NOT NULL,
  `fixedInstant` INTEGER NOT NULL,
  `recurrenceType` TEXT NOT NULL,
  `recurrenceInterval` INTEGER NOT NULL,
  `daysOfWeekMask` INTEGER NOT NULL,
  `dayOfMonth` INTEGER NOT NULL,
  `deliveryMode` TEXT NOT NULL,
  `status` TEXT NOT NULL,
  `language` TEXT NOT NULL,
  `createdAt` INTEGER NOT NULL,
  `updatedAt` INTEGER NOT NULL,
  `completedAt` INTEGER,
  `lastFiredAt` INTEGER,
  `snoozeUntil` INTEGER,
  `snoozeCount` INTEGER NOT NULL,
  `audioPath` TEXT
);
CREATE INDEX IF NOT EXISTS `index_reminders_status` ON `reminders` (`status`);
CREATE INDEX IF NOT EXISTS `index_reminders_triggerAt` ON `reminders` (`triggerAt`);
```

| Colonne | Type | Rôle |
| --- | --- | --- |
| `id` | INTEGER PK autogénéré | Identifiant ; sert aussi de base aux `requestCode` d'alarme et aux ids de notification |
| `text` | TEXT | Tâche en langage naturel (nettoyée) |
| `triggerAt` | INTEGER (epoch ms) | Prochaine occurrence (prochaine échéance pour une récurrence) |
| `localDate` | TEXT (`yyyy-MM-dd`) | Date locale de l'occurrence (utilisée si fuseau modifié et `fixedInstant=false`) |
| `localTime` | TEXT (`HH:mm[:ss]`) | Heure locale de l'occurrence |
| `zoneId` | TEXT | Fuseau de référence (ex. `Europe/Paris`) |
| `fixedInstant` | INTEGER (bool 0/1) | Si vrai, l'instant reste fixe même si le fuseau change |
| `recurrenceType` | TEXT | `NONE`, `DAILY`, `WEEKLY`, `MONTHLY`, `YEARLY` |
| `recurrenceInterval` | INTEGER | Intervalle ≥ 1 (tous les N jours/semaines/mois/ans) |
| `daysOfWeekMask` | INTEGER | Masque des jours (lundi = bit 0, …, dimanche = bit 6) pour `WEEKLY` |
| `dayOfMonth` | INTEGER | Jour du mois pour `MONTHLY` (borné à la longueur du mois) |
| `deliveryMode` | TEXT | `SPOKEN`, `CALL`, `NOTIFICATION` |
| `status` | TEXT | `ACTIVE`, `FIRED`, `DONE`, `CANCELLED`, `MISSED` |
| `language` | TEXT | Langue du rappel : `en`, `fr`, `ar` (minuscules) |
| `createdAt` / `updatedAt` | INTEGER | Horodatages de création/mise à jour |
| `completedAt` | INTEGER NULL | Date de fin (Terminé/Annulé) |
| `lastFiredAt` | INTEGER NULL | Dernier déclenchement |
| `snoozeUntil` | INTEGER NULL | Nouvelle échéance après snooze (prioritaire sur `triggerAt` pour le tri et le déclenchement) |
| `snoozeCount` | INTEGER | Nombre de snoozes |
| `audioPath` | TEXT NULL | Chemin absolu d'un mémo vocal `.m4a` (dans `filesDir/memos/`) |

### Table `history`

```sql
CREATE TABLE IF NOT EXISTS `history` (
  `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
  `reminderId` INTEGER NOT NULL,
  `text` TEXT NOT NULL,
  `scheduledAt` INTEGER NOT NULL,
  `eventAt` INTEGER NOT NULL,
  `outcome` TEXT NOT NULL,
  `deliveryMode` TEXT NOT NULL
);
CREATE INDEX IF NOT EXISTS `index_history_reminderId` ON `history` (`reminderId`);
CREATE INDEX IF NOT EXISTS `index_history_eventAt` ON `history` (`eventAt`);
```

Aucune clé étrangère : l'historique conserve le texte et le mode même après suppression du rappel. Il n'est pas purgé automatiquement ; l'écran Historique lit les 1000 dernières entrées (`ORDER BY eventAt DESC LIMIT 1000`) et un bouton permet de vider la table.

### Énumérations

| Enum (décompilé) | Valeurs | Usage |
| --- | --- | --- |
| `t2.EnumC1365a` | `SPOKEN`, `CALL`, `NOTIFICATION` | Mode de livraison |
| `t2.EnumC1366b` | `DELIVERED`, `DONE`, `SNOOZED`, `CANCELLED`, `MISSED`, `DELETED`, `RESCHEDULED` | Résultat journalisé dans `history.outcome` |
| `t2.EnumC1367c` | `EN`, `FR`, `AR` (champ `d` = `en`/`fr`/`ar`) | Langue de l'app, des rappels, de la voix |
| `t2.EnumC1370f` | `NONE`, `DAILY`, `WEEKLY`, `MONTHLY`, `YEARLY` | Récurrence |
| `t2.EnumC1371g` | `ACTIVE`, `FIRED`, `DONE`, `CANCELLED`, `MISSED` | Statut |
| `s2.EnumC1317a` | `MAIN`, `SNOOZE` | Type d'alarme |
| `p2.d` | `AUTO`, `VOSK`, `SYSTEM`, `DIALOG` | Moteur de reconnaissance |
| `p2.r` | thème (`SYSTEM`, `LIGHT`, `DARK`) | Thème |
| `p2.s` | style de message (`FRIENDLY`, `SHORT`, `CUSTOM`) | Message de livraison |
| `p2.Z` | langue de réponse (`FOLLOW`, `EN`, `FR`, `AR`…) | Langue des messages |

### Requêtes remarquables du DAO

- Actifs triés par échéance réelle : `SELECT * FROM reminders WHERE status = 'ACTIVE' ORDER BY COALESCE(snoozeUntil, triggerAt) ASC`
- Dernier actif créé (annuler le dernier) : `SELECT * FROM reminders WHERE status = 'ACTIVE' ORDER BY createdAt DESC, id DESC LIMIT 1`
- Déclenchés (section « à traiter ») : `SELECT * FROM reminders WHERE status = 'FIRED' ORDER BY lastFiredAt DESC`
- Fenêtre d'anticipation : `SELECT * FROM reminders WHERE status = 'ACTIVE' AND triggerAt BETWEEN ? AND ?`
- Tous (export) : `SELECT * FROM reminders ORDER BY createdAt ASC`

## 2.2 Préférences DataStore

Fichier Preferences unique (DataStore Preferences 1.1.1). Le nom exact du fichier `.preferences_pb` est construit dans une méthode non décompilée (`C/i.b()`) et n'a pas pu être confirmé. Les clés (définies dans `p2.m`, lues/écrites dans `p2.p`/`p2.o`, exposées via le modèle `p2.b`) :

| Clé | Type | Rôle |
| --- | --- | --- |
| `ui_language` | String | Langue de l'interface (`system`, `en`, `fr`, `ar`) |
| `recognition_lang` | String | Langue de reconnaissance vocale (`en`/`fr`/`ar`) |
| `response_lang` | String | Langue des réponses (`""` = suivre l'app, sinon `en`/`fr`/`ar`) |
| `recognition_engine` | String | `AUTO`, `VOSK`, `SYSTEM`, `DIALOG` |
| `activation_phrase` | String | Phrase de réveil (défauts : « hey ami », « salut ami », « يا صديقي ») |
| `background_listening` | Boolean | Activation en arrière-plan |
| `tts_voice_en` / `tts_voice_fr` / `tts_voice_ar` | String | Voix TTS choisie par langue |
| `speech_rate` | Float | Débit de parole |
| `default_delivery` | String | Mode de livraison par défaut (`SPOKEN`/`CALL`/`NOTIFICATION`) |
| `ask_delivery` | Boolean | Demander le mode à chaque rappel |
| `snooze_minutes` | Int | Durée de snooze par défaut |
| `spoken_volume` | Float | Volume de la voix |
| `speech_stream` | String | Flux audio (alarme, média, notification) |
| `respect_silent` | Boolean | Respecter le mode silencieux |
| `spoken_repeat` | Int | Nombre de répétitions de l'annonce |
| `spoken_confirmations` | Boolean | Confirmations vocales |
| `always_confirm` | Boolean | Toujours demander confirmation avant création |
| `use_default_period_times` | Boolean | Utiliser les heures par défaut pour les périodes vagues |
| `morning_time` / `afternoon_time` / `evening_time` / `night_time` | String | Heures par défaut (matin, après-midi, soir, nuit) |
| `follow_tz` | Boolean | Suivre le fuseau horaire de l'appareil |
| `theme` | String | `SYSTEM`, `LIGHT`, `DARK` |
| `template_style` | String | `FRIENDLY`, `SHORT`, `CUSTOM` |
| `custom_template` | String | Modèle personnalisé avec `{task}` |
| `notification_sound` | Boolean | Son des notifications |
| `activation_sound` | Boolean | Bip + vibration à l'activation |
| `model_consent` | Boolean | Consentement au téléchargement des modèles Vosk |
| `onboarding_done` | Boolean | Onboarding terminé |
| `voice_memo_mode` | Boolean | Mode mémo vocal |
| `memo_intro` | Boolean | Annonce vocale d'introduction du mémo |
| `memo_auto_stop` | Boolean | Arrêt automatique après un silence (≈ 2 s) |
| `dynamic_color` | Boolean | Couleurs dynamiques (Material You) |

> Les valeurs par défaut exactes sont construites dans le composant d'injection (`n2.C1114b`, méthode non décompilée). Les valeurs visibles dans l'UI et les libellés de chaînes permettent de les retrouver en grande partie ; à confirmer lors de la réécriture (choix libre de toute façon).

## 2.3 Fichiers et sauvegardes système

- `filesDir/vosk/<lang>/` : modèles Vosk installés (`en`, `fr`, `ar`). Exclus de la sauvegarde Android (`backup_rules.xml`, `data_extraction_rules.xml`).
- `filesDir/vosk/<lang>.staging` (dossier temporaire d'import/suppression).
- `filesDir/memos/memo-<uuid>.m4a` : mémos vocaux (MediaRecorder : AAC, MPEG_4, mono, 44,1 kHz, 96 kb/s).
- `filesDir/last_crash.txt`, `filesDir/last_error.txt` : journaux d'erreur.
- `shared_prefs` / base : `ami.db` (et ses journaux WAL/SHM).

## 2.4 Format de sauvegarde JSON

Construit par `q2.C1234a` à partir de `com.ami.assistant.data.backup.BackupFile` et `BackupReminder` (kotlinx.serialization, `encodeDefaults = false`, donc les champs égaux à leur valeur par défaut sont omis à l'export).

### `BackupFile`

| Champ | Type | Défaut | Obligatoire |
| --- | --- | --- | --- |
| `app` | String | `"Ami"` | oui (validé égal à `"Ami"`) |
| `format` | Int | `1` | non |
| `exportedAt` | Long (epoch ms) | — | oui |
| `reminders` | liste de `BackupReminder` | — | oui |

### `BackupReminder`

| Champ | Type | Défaut | Exporté seulement si ≠ défaut |
| --- | --- | --- | --- |
| `text` | String | — | toujours |
| `triggerAt` | Long | — | toujours |
| `localDate` | String | — | toujours |
| `localTime` | String | — | toujours |
| `zoneId` | String | — | toujours |
| `fixedInstant` | Bool | `false` | oui |
| `recurrenceType` | String | `"NONE"` | oui |
| `recurrenceInterval` | Int | `1` | oui |
| `daysOfWeekMask` | Int | `0` | oui |
| `dayOfMonth` | Int | `0` | oui |
| `deliveryMode` | String | `"NOTIFICATION"` | oui |
| `status` | String | `"ACTIVE"` | oui |
| `language` | String | `"en"` | oui |
| `createdAt` | Long | — | toujours |
| `audioPath` | String? | `null` | oui |

Exemple minimal :

```json
{
  "app": "Ami",
  "format": 1,
  "exportedAt": 1767000000000,
  "reminders": [
    {
      "text": "appeler maman",
      "triggerAt": 1767003600000,
      "localDate": "2026-12-29",
      "localTime": "18:00",
      "zoneId": "Europe/Paris",
      "createdAt": 1766990000000
    }
  ]
}
```

### Import / export

- **Export** (`v2.i0`) : charge tous les rappels, sérialise en JSON avec `exportedAt = now`, propose un fichier via `ACTION_CREATE_DOCUMENT` (DocumentFile/SAF) et écrit le texte.
- **Import** (`v2.k0`) : lit le texte du fichier choisi (SAF), parse, exige `app == "Ami"`, transforme chaque entrée en `p2.e` avec **un nouvel id auto** et `updatedAt = now` (les champs fournis sont conservés tels quels, y compris `status`, `lastFiredAt`, `snooze*`, `audioPath`), insère en lot via `s2.r.k(liste)`, puis **ré-arme toutes les alarmes** (`s2.r.o()`). Les messages `import_done` (nombre importé) / `import_failed` sont affichés.
- **Non géré** : pas de versioning autre que `format = 1`, pas de fusion/dédoublonnage, pas de validation sémantique poussée (statuts inconnus, `audioPath` pointant vers un fichier absent, occurrences passées), l'import **ajoute** sans remplacer ni vider.
- L'historique et les réglages ne sont pas exportés.
