# 5. Interface, réglages et diagnostic

L'interface est entièrement en **Jetpack Compose Material 3** (`Theme.Ami`, couleur principale `#00897B`, fond `#F7FAF9`, thème clair/sombre/système + couleurs dynamiques). Les composants d'écran sont dans `w2.*`, les ViewModels dans `v2.*`.

## 5.1 Navigation

`MainActivity` (`singleTask`) porte la navigation et accepte :

- le lancement normal (MAIN/LAUNCHER) ;
- `android.intent.action.VOICE_COMMAND`, `android.intent.action.ASSIST` (assistant système) ;
- les actions `com.ami.assistant.action.TALK` (ouvrir l'accueil en écoute) et `com.ami.assistant.action.MEMO` (démarrer un mémo vocal) ;
- un extra `route` pour ouvrir directement un écran (`home`, `reminders`, `history`, `settings`, `memo`, `settings/language`, `settings/voice`, `settings/delivery`, `settings/diagnostics`, `settings/privacy`, …) ;
- un extra `resume_listening` (notification après redémarrage/mise à jour) qui propose de relancer l'écoute en arrière-plan.

Onglets principaux : **Accueil**, **Rappels**, **Historique**, **Réglages**.

### Raccourcis et tuile

- **Raccourcis dynamiques** (`O3.b` / ShortcutManagerCompat, enregistrés au démarrage) : « Parler à Ami » (action `TALK`, icône micro) et « Mémo vocal » (action `MEMO`).
- **Tuile de réglages rapides** `AmiTileService` : ouvre `MainActivity` avec l'action `TALK`.

## 5.2 Écran Accueil (assistant conversationnel)

- En-tête de conversation avec message d'accueil, titre/sous-titre, état de l'assistant.
- **Bouton micro** avec phases : repos, écoute, réflexion, parole (animation/indicateur).
- **Saisie clavier** de secours (l'utilisateur peut toujours taper sa phrase).
- **Puces de création rapide** : `+10 min`, `+30 min`, `+1 h`, « Ce soir 20:00 », « Demain 08:00 » (`quick_10min`, `quick_30min`, `quick_1h`, `quick_tonight`, `quick_tomorrow`).
- Bulle d'aide quand aucun rappel n'existe (`home_empty_hint`), astuce sur le rôle de l'assistant.
- Bandeau « configuration nécessaire » si un prérequis manque (permissions, modèle, etc.), et état de l'écoute en arrière-plan.
- Réponses de l'assistant : texte + TTS éventuel ; questions de précision ou de confirmation avec oui/non ; retour à l'écoute après réponse.
- Bouton retour/fermer pour quitter une conversation en cours.

## 5.3 Écran Rappels

- **Filtres** : Tous / Aujourd'hui / Récurrents ; **recherche** textuelle.
- **À venir** : liste triée par échéance (`COALESCE(snoozeUntil, triggerAt)`), avec texte, date/heure, récurrence, mode de livraison, indicateur de snooze.
- **À traiter** (`needs_attention`) : rappels au statut `FIRED` (livrés, pas encore terminés), avec actions rapides.
- **Actions** (feuille inférieure) : modifier, marquer comme terminé, annuler, supprimer ; confirmations pour les actions destructives ; suppression de tous les rappels dans les réglages.
- **Prochain rappel** mis en avant (widget/carte), état vide avec astuce.
- **Dialogue de création/édition** : texte, date, heure, récurrence (type, intervalle, jours, jour du mois), mode de livraison, choix du mémo audio éventuel.

## 5.4 Écran Historique

- Liste des 1000 derniers événements (`eventAt` décroissant) : texte du rappel, résultat (`DELIVERED`, `DONE`, `SNOOZED`, `CANCELLED`, `MISSED`, `DELETED`, `RESCHEDULED`), date/heure de l'événement, mode de livraison, date planifiée.
- Bouton **vider l'historique** avec confirmation (`delete_confirm_title`).

## 5.5 Écran Appel simulé (`ReminderCallActivity`)

- Deux états : appel entrant (sonnerie + vibration) et appel en cours.
- Textes : `call_incoming_title`, `call_in_progress`, `call_missed_title`, `call_not_real` (précision que ce n'est pas un vrai appel).
- Actions : Répondre, Refuser, Raccrocher, Répéter, Snooze ; dure pendant la lecture TTS/mémo ou jusqu'à l'action utilisateur.

## 5.6 Réglages

Les réglages sont regroupés en sections (écrans dédiés et/ou sections) : **Langue et voix**, **Activation vocale**, **Livraison des rappels**, **Permissions et dépannage / diagnostic**, **Confidentialité et données**, **Thème**, **Rôle de l'assistant**.

### Langue et voix
- Langue de l'application (`ui_language`), langue des réponses (`response_lang` : suivre l'app ou fixe), langue de reconnaissance (`recognition_lang`), moteur (`recognition_engine`).
- **Modèles hors ligne** : état par langue, téléchargement (avec consentement), import d'un ZIP, suppression.
- **Synthèse vocale** : voix par langue, débit, volume, flux audio, test, respect du mode silencieux, répétitions, confirmations vocales.
- **Mémo vocal** : mode mémo, introduction vocale, arrêt automatique.

### Activation vocale
- Écoute en arrière-plan (interrupteur, nécessite les permissions + modèle).
- Phrase d'activation (champ texte, enregistrement/tests), son d'activation (bip + vibration).
- Rappel des limitations (service de premier plan, reprise après redémarrage, restrictions constructeur).

### Livraison des rappels
- Mode de livraison par défaut (`SPOKEN`/`CALL`/`NOTIFICATION`), « demander à chaque fois » (`ask_delivery`).
- Durée de snooze par défaut.
- Heures par défaut des périodes vagues (matin, après-midi, soir, nuit) + interrupteur `use_default_period_times`.
- Suivre le fuseau horaire (`follow_tz`).
- Style des messages : **Amical** (`FRIENDLY`), **Court** (`SHORT`), **Personnalisé** (`CUSTOM` avec `{task}` et aperçu).
- Nombre de répétitions, mode silencieux, son des notifications.

### Permissions et dépannage (diagnostic)
Vérifications en direct, avec bouton « accorder » ou « ouvrir les réglages » :
- notifications (permission API 33+ et canal activé) ;
- alarmes exactes (`canScheduleExactAlarms`, API 31+) ;
- intention plein écran (`canUseFullScreenIntent`, API 34+) ;
- optimisation batterie (exempté ou restreint) ;
- microphone (`RECORD_AUDIO`) ;
- modèles hors ligne par langue ;
- reconnaissance système (hors ligne disponible / peut nécessiter le réseau / absente) ;
- TTS (langue installée/supportée) ;
- alarmes actives programmées (compteur).
- **Ré-armer les alarmes** manuellement (`s2.r.o`).
- **Conseils constructeurs** : Xiaomi/Redmi/POCO, Samsung, Huawei/Honor, OPPO/realme/OnePlus, vivo, et conseils génériques (autonomie, démarrage auto, verrouillage en arrière-plan).
- Export/partage du rapport d'erreur (`last_crash.txt`/`last_error.txt`).

### Confidentialité et données
- **Exporter** les rappels en JSON (sélecteur de fichiers), **importer** un fichier JSON.
- **Supprimer toutes les données** (confirmation `delete_all_confirm`) : rappels, historique, mémos, modèles, réglages.
- **Déclaration de confidentialité** (`privacy_statement`) : fonctionnement hors ligne, données locales, pas de compte ni de clé API, seul téléchargement optionnel des modèles Vosk, avertissement si le reconnaisseur système peut utiliser le réseau.
- **Limitations** (`limitations_text`) : retards/arrêts possibles par Android et les surcouches constructeur, retards sans alarmes exactes, annulation des alarmes en cas d'arrêt forcé, contraintes de l'écoute en arrière-plan, etc.

### Thème
- Système / Clair / Sombre + couleurs dynamiques (Android 12+) (`dynamic_color`).

### Rôle de l'assistant
- Encart expliquant comment définir Ami comme **assistant numérique par défaut** de l'appareil (comme « Hey Google ») : texte `assistant_role_text`, bouton `assistant_role_button`, état actif `assistant_role_on` ; Ami répond alors aux intents `ASSIST` / `VOICE_COMMAND`.

## 5.7 Dialogues et confirmations notables

- Consentement au téléchargement des modèles (`download_consent_title`, `download_consent_text`).
- Modèle personnalisé (`custom_template`) avec aide sur `{task}`.
- Confirmations de suppression (rappel, tout, historique), import/export (`import_done`, `import_failed`), choix de fichier.
- Dialogs d'erreur (micro, reconnaissance, TTS, modèle) et notices diverses.

## 5.8 Chaînes et traductions

- 323 chaînes applicatives en EN/FR/AR extraites dans `design/app_strings.json` et `design/app_strings.csv`.
- Les traductions FR et AR couvrent toutes les chaînes applicatives (hors `jna_library_appname`, chaîne technique de JNA sans traduction).
- `limitations_text` et `privacy_statement` sont des textes multi-lignes (guillemets dans les ressources XML).
