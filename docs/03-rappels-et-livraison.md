# 3. Rappels : cycle de vie, planification et livraison

## 3.1 Cycle de vie d'un rappel

```
création ──► ACTIVE ──(alarme MAIN)──► FIRED ──(Terminé)──► DONE
               │                          │
               │                          ├─(Snooze)──► ACTIVE (snoozeUntil, snoozeCount+1)
               │                          ├─(récurrence)──► ACTIVE (occurrence suivante + ré-armement MAIN)
               │                          └─(Ignorer/expiré)──► MISSED / DONE
               ├─(suppression douce/annulation)──► CANCELLED
               └─(suppression définitive)──► ligne supprimée + historique DELETED
```

- Un rappel **non récurrent** passe à `FIRED` au déclenchement (`s2.r.a`).
- Un rappel **récurrent** reste `ACTIVE` : `s2.r.a` calcule l'occurrence suivante et ré-arme une alarme `MAIN`.
- Les transitions sont journalisées dans `history` (`DELIVERED`, `DONE`, `SNOOZED`, `CANCELLED`, `MISSED`, `DELETED`, `RESCHEDULED`).

## 3.2 Calcul de l'occurrence suivante (`r2.F.y`, `r2.F.w`)

Fonction `F.y(recurrence, localDate, localTime, zoneId, instantDeRéférence)` : renvoie un `ZonedDateTime` ou `null` (échec). `F.r(date, time, zone)` résout une date/heure locale dans un fuseau (gère les transitions DST).

| Récurrence | Règle |
| --- | --- |
| `NONE` | Pas d'occurrence suivante |
| `DAILY` | Date de référence + `recurrenceInterval` jours (ou jour suivant tant que l'instant calculé ≤ référence), même heure locale |
| `WEEKLY` | `recurrenceInterval` semaines + jours autorisés par `daysOfWeekMask` (lundi = bit 0 … dimanche = bit 6) ; jour d'ancrage par défaut si le masque est nul ; prise en compte du fuseau |
| `MONTHLY` | `recurrenceInterval` mois, jour `dayOfMonth` **borné à la longueur du mois** (ex. 31 → 30/28) |
| `YEARLY` | `recurrenceInterval` années, même mois/jour ; 29 février **borné** au 28 février les années non bissextiles |

Pour une alarme qui se déclenche, la référence est `max(now, triggerAt)` afin qu'une occurrence manquée ne soit pas rejouée dans le passé et que la suivante soit toujours strictement dans le futur.

Fuseau : `follow_tz` (réglage) et `fixedInstant` (rappel) :
- `fixedInstant = true` : l'instant absolu ne bouge pas ;
- sinon la date/heure locale (`localDate`, `localTime`) est re-résolue dans `zoneId` (ou dans le fuseau courant si `follow_tz` est actif), ce qui décale l'échéance lors d'un changement de fuseau ou d'heure.

## 3.3 Alarmes (`o2.c`)

- **Request code** : `((id * 2) + kind.ordinal()) % Integer.MAX_VALUE` (`MAIN` = 0, `SNOOZE` = 1).
- **Intent** : `AlarmReceiver`, action `com.ami.assistant.action.FIRE`, data `ami://reminder/<id>/<KIND>`, extras `id`, `kind`, `at`.
- **Programmation** (`d(id, kind, at)`), flag `FLAG_UPDATE_CURRENT | FLAG_IMMUTABLE` (201326592) :
  - si API ≥ 31 et `AlarmManager.canScheduleExactAlarms()` (ou API < 31) : `setAlarmClock(AlarmClockInfo(at, PendingIntent vers MainActivity), broadcast)` — mode horloge, exact et visible ;
  - sinon : `setAndAllowWhileIdle(0, at, broadcast)` (inexact, peut être retardé) ; en cas de `SecurityException`, repli identique avec log `AmiAlarms: Exact alarm refused, using inexact alarm`.
- **Annulation** (`a(id, kind)`) : `cancel` du PendingIntent puis `broadcast.cancel()`.

### Réception

- `AlarmReceiver` (`o2.a`) reçoit `FIRE` et appelle le traitement de `s2.r` (`m(id, kind, at)`), qui :
  1. charge le rappel, vérifie qu'il est `ACTIVE` et que l'échéance correspond (l'alarme obsolète est ignorée) ;
  2. applique la transition (`FIRED` ou occurrence suivante + ré-armement `MAIN`) ;
  3. enregistre l'événement dans l'historique (`DELIVERED`, ou `MISSED` si trop en retard — seuil exact non confirmé, méthode `s2.r.m` non décompilée) ;
  4. construit un `Delivery(reminder, occurrenceAt, late)` (`s2.b`) et déclenche la livraison selon `deliveryMode`.
- `ReminderActionReceiver` (`o2.e`) traite les actions utilisateur (`DONE`, `SNOOZE`, `DISMISS`, `CANCEL`, `TALK`, …) avec les extras `id`, `minutes` ; termine par `PendingResult.finish()`.
- `SystemEventReceiver` (`o2.f`) gère boot, mise à jour de paquet, changement d'heure/fuseau, octroi/retrait des alarmes exactes : ré-arme les rappels actifs (`s2.r.o`) et, après redémarrage/mise à jour, publie la notification `status_v1` invitant à reprendre l'écoute en arrière-plan (`resume_listening`).

## 3.4 Notifications et livraison (`r2.C1304c`)

### Canaux (créés dans `AmiApp`)

| Canal | Importance | Son / vibration | Usage |
| --- | --- | --- | --- |
| `reminders_v1` | HIGH (4) | son de notification par défaut (usage alarme), vibration | Rappels et appels quand le mode silencieux n'est pas respecté |
| `reminders_silent_v1` | HIGH (4) | aucun son, vibration | Rappels quand `respect_silent` est actif |
| `reminder_calls_v1` | HIGH (4) | sonnerie (usage sonnerie), vibration `[0, 800, 600, 800, 600, 800]` | Mode `CALL` |
| `listening_v1` | LOW (2) | muet, sans badge | Notification permanente de `WakeWordService` (id 9001) |
| `speaking_v1` | LOW (2) | muet, sans badge | Notification permanente de `SpeakService` (id 9002) |
| `status_v1` | LOW (2) | muet | Invite « reprendre l'écoute » après boot/mise à jour, et autres statuts |

### Identifiants

- Rappel : `((id % 1_000_000) * 4) + 1`
- Appel : idem `+ 2`
- Action « lire » / service : idem `+ 3`
- Services de premier plan : `9001` (écoute), `9002` (parole), `9003` (statut)

### Contenu et comportement

- Le texte affiché est construit par le formateur de messages (`u2.O`, voir 3.5) avec le style choisi.
- Les notifications de rappel utilisent le canal silencieux ou normal selon `respect_silent`, et déclenchent une **intention plein écran** vers `ReminderAlertActivity` ou `ReminderCallActivity` lorsque l'autorisation `USE_FULL_SCREEN_INTENT` est accordée (et le mode silencieux respecté le cas échéant).
- Actions de notification : **Terminé** (`DONE`), **Snooze** (`SNOOZE`, avec `minutes`), **Ignorer** (`DISMISS`) ; une action d'ouverture et éventuellement de lecture y sont associées.
- Les rappels livrés restent visibles dans l'onglet Rappels, section « à traiter » (`needs_attention`), tant qu'ils ne sont pas terminés/ignorés/snoozés.

### Modes de livraison

| Mode | Ce qui se passe au déclenchement |
| --- | --- |
| `NOTIFICATION` | Notification avec actions ; pas de plein écran ni de voix |
| `SPOKEN` | Notification + activité plein écran `ReminderAlertActivity` ; si `speak=true` (ou audio présent) lance `SpeakService` (TTS ou mémo `.m4a`), boutons Terminé / Snooze / Ignorer / Répéter |
| `CALL` | Notification d'appel + activité plein écran `ReminderCallActivity` simulant un appel entrant (répondre / refuser), puis en cours d'appel (raccrocher / répéter / snooze), avec lecture vocale ; `answer=true` démarre directement en appel |

### Activités plein écran

- **`ReminderAlertActivity`** : extras `id`, `msg`, `lang`, `speak`. Affiche le message, lance `SpeakService` si demandé, gère la fin (Terminé/Snooze/Ignorer), met à jour l'historique et le statut.
- **`ReminderCallActivity`** : extras `id`, `msg`, `lang`, `answer`. Sonne (vibration/sonnerie via le canal `reminder_calls_v1`), boutons Répondre / Refuser, puis Raccrocher / Répéter / Snooze ; état « appel manqué » si refusé/expiré.
- **`SpeakService`** : extras `id`, `text`, `lang`, `audio` ; action `STOP_SPEAKING`. Service de premier plan `mediaPlayback` (id 9002, canal `speaking_v1`). Lit le fichier audio si fourni, sinon synthèse TTS ; s'arrête à la fin.

## 3.5 Style des messages de livraison (`u2.O`, `r2.C1304c`)

- **`FRIENDLY`** (défaut) : 5 gabarits anglais, 4 français, 4 arabes, choisis aléatoirement ; insertion de « to » devant les verbes anglais, élision française (« de appeler » → « d'appeler ») ; exemples de variantes amicales du type « Petit rappel : … », « C'est l'heure de … ».
- **`SHORT`** : `Reminder: <tâche>` / `Rappel : <tâche>` / `تذكير: <tâche>`.
- **`CUSTOM`** : utilise le modèle personnalisé `custom_template` en remplaçant `{task}` ; si vide, retombe sur `FRIENDLY`.
- **Mémo vocal** : si le rappel a un `audioPath`, introduction spécifique selon la langue (EN/FR/AR codés en dur dans `r2.C1304c.e`) puis lecture du mémo.

## 3.6 Snooze, Terminé, Ignorer

- **Snooze** : `snoozeUntil = now + minutes` (minutes par défaut = `snooze_minutes`), `snoozeCount++`, statut reste `ACTIVE`, alarme `MAIN` (ou `SNOOZE` selon la source) ré-armée sur `snoozeUntil` ; le tri des actifs utilise `COALESCE(snoozeUntil, triggerAt)`. Historique : `SNOOZED`.
- **Terminé** : `DONE`, `completedAt = now` ; pour un rappel récurrent, la récurrence s'arrête (le rappel n'est plus actif) ; historique : `DONE`.
- **Ignorer** : `DISMISS` sur un rappel `FIRED` le marque `MISSED` (ou `DONE` selon l'état) ; historique : `MISSED`/`DONE`.
- **Annuler le dernier** (voix/texte) : passe le dernier rappel actif à `CANCELLED`, retire l'alarme, historique : `CANCELLED`.
- **Supprimer** : retire la ligne `reminders`, annule l'alarme, historique : `DELETED` (le mémo audio n'est pas supprimé du disque par ce chemin).
- **Reporter/replanifier** (voix/texte ou modification) : met à jour date/heure/récurrence, ré-arme l'alarme, historique : `RESCHEDULED`.
