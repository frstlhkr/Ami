# Feuille de route et propositions

Ce document rassemble les propositions de refonte technique, d'évolutions fonctionnelles et d'améliorations de design, classées par priorité. Rien n'est encore tranché : chaque section indique les arbitrages à faire.

## 1. Stratégie de code : que reconstruit-on ?

| Option | Description | Avantages | Inconvénients |
| --- | --- | --- | --- |
| **A. Réécriture Kotlin/Compose propre** (recommandée) | Nouveau projet lisible, modules clairs, spécifications issues de cette analyse, ressources et traductions reprises de l'APK | Maintenable, testable, base saine pour toutes les évolutions | Plus de travail initial ; risque d'écarts fonctionnels à couvrir par des tests |
| B. Reconstruction fidèle | Reproduire au plus près l'architecture et l'UI d'origine | Comportement identique à l'existant | Le code d'origine est obfusqué et partiellement illisible ; les défauts de conception seraient conservés |
| C. Patch ciblé de l'APK | Modifier l'APK existant (smali/outils) | Rapide à court terme | Non maintenable, fragile à chaque mise à jour, pratique douteuse vis-à-vis des règles de distribution |

Si l'on choisit A, je propose la structure suivante :

```
app/            # UI Compose, ViewModels, MainActivity, services, receivers
core/model/     # Reminder, enums, BackupFile/Reminder (kotlinx.serialization)
core/time/      # calcul des occurrences (récurrences, DST, fuseaux) — 100 % Kotlin pur
core/data/      # Room (mêmes tables ou migration), DataStore, dépôt, sauvegarde
core/nlp/       # parseurs EN/FR/AR, machine à états, formateur de messages — 100 % Kotlin pur
core/speech/    # abstractions SpeechEngine/TtsEngine/WakeWord + implémentations Vosk/Android
```

Objectif : `core/time` et `core/nlp` sans dépendance Android, couverts par des tests unitaires exécutés en CI.

## 2. Fiabilité des rappels (priorité n°1)

L'application d'origine repose sur `AlarmManager` + receivers, avec ré-armement au boot, après mise à jour, changement d'heure/fuseau, lancement et action manuelle. C'est le bon socle, mais perfectible :

- **Toujours utiliser `setAlarmClock` quand c'est possible** ; si `canScheduleExactAlarms()` est faux, afficher une bannière persistante plutôt qu'un retard silencieux. Ajouter un test/écran de diagnostic montrant l'écart entre l'heure prévue et l'heure réelle de livraison.
- **Ré-armement systématique** : après chaque livraison, après chaque modification, au boot, à chaque changement d'heure/fuseau, et via un `WorkManager` périodique de secours (ex. toutes les 15 min) qui vérifie la cohérence base ↔ alarmes programmées (les API `AlarmManager.getNextAlarmClock()` ne suffisent pas ; on peut comparer un journal d'alarmes programmées).
- **Reprise après arrêt forcé** : documentée comme limite ; proposer un rappel visuel dans l'UI et, au prochain lancement, un écran « X rappels ont été désarmés, réarmer ? ».
- **Occurrences manquées** : définir explicitement la politique (livrer en retard avec mention, ou marquer `MISSED`) et la rendre testable. Aujourd'hui le seuil de `late` est dans une méthode non décompilée.
- **Snooze** : clarifier la sémantique (`snoozeUntil` prioritaire, `snoozeCount`, alarme `MAIN` vs `SNOOZE`) et ajouter « snooze jusqu'à ce soir », « +10 min », « +1 h » directement sur les notifications.

## 3. Refonte du langage naturel (cœur métier)

Les parseurs actuels sont des machines à expressions régulières par langue, avec une machine à états (Idle, AwaitTask, AwaitTime, AwaitConfirm, AwaitDelivery, AwaitMoveConfirm, AwaitMoveTime). C'est local, rapide et prévisible : à conserver, mais à structurer :

- **Séparer** la normalisation (nombres, diacritiques, chiffres arabo-indiens, ponctuation), les extracteurs (date, heure, récurrence, mode de livraison, politesses) et la décision d'intention. Chaque extracteur retourne un résultat typé avec les spans consommés.
- **Tests golden** : constituer un corpus de plusieurs centaines de phrases réelles EN/FR/AR (y compris fautes de transcription Vosk, dialectes arabes, nombres en lettres, « dans une heure et demie », « à 8 h moins le quart », « après-demain soir »…) avec la sortie attendue. C'est le meilleur garde-fou contre les régressions.
- **Combler les lacunes connues** : « dans une heure et demie », « à 8 h moins le quart », « tous les deux jours », « du lundi au vendredi », « le dernier jour du mois », « ce week-end », « dans 2 h 30 », « à 7 h pile », heures sur 12 h avec AM/PM explicite en français, dates vocales (« le douze trois »), multi-intentions (« annule-le et rappelle-moi demain à 8 h ») à trancher.
- **Réponses** : messages d'erreur précis (« je n'ai pas compris l'heure », « ce moment est déjà passé, voulez-vous demain à 8 h ? ») et propositions de correction.
- **Option future** : un mode « compréhension avancée » 100 % local (petit modèle) ou un fallback en ligne **opt-in** et clairement signalé ; à ne pas mettre dans le chemin par défaut, car l'app se veut hors ligne.

## 4. Voix

- **Téléchargement des modèles Vosk** : vérifier l'intégrité (taille + SHA-256 connus pour chaque modèle et version), permettre la reprise, afficher la progression, vérifier l'espace libre, gérer l'annulation. Aujourd'hui le contrôle se limite à la structure du ZIP.
- **Import ZIP** : conserver la protection anti-zip-slip et ajouter une limite de taille/d'entrées.
- **Abstraction `SpeechEngine`** propre (résultats partiels, silence, erreurs, annulation) pour rendre AUTO/VOSK/SYSTEM/DIALOG interchangeables et testables.
- **Écoute en arrière-plan** : clarifier le cycle de vie (démarrage seulement si permission micro + notification + modèle prêts), bouton d'arrêt immédiat, gestion de l'audio focus (pause de la musique, reprise), modes silencieux/DND, et diagnostic indiquant pourquoi le service s'est arrêté.
- **TTS** : fallback automatique si la voix sélectionnée a disparu, test de voix intégré, contrôle du volume par flux.
- **Mémos vocaux** : nettoyer les fichiers orphelins (rappel supprimé, import), afficher la durée, permettre la ré-écoute dans l'édition du rappel, limiter la durée pour éviter de remplir le stockage.

## 5. Données, sauvegarde et confidentialité

- **Sauvegarde versionnée** : passer à `format = 2` avec rétrocompatibilité de lecture v1, inclure optionnellement les réglages, valider statuts/énumérations/`audioPath`, dédupliquer ou proposer « remplacer / fusionner / ajouter », et restaurer de manière atomique (transaction). Aujourd'hui l'import ajoute sans vérifier et ré-arme tout.
- **Migrations Room** : définir un schéma exporté et des migrations explicites (l'APK n'en déclare aucune). Si l'on veut importer les données d'une installation existante, conserver la compatibilité du schéma ou passer par l'export JSON.
- **Rétention de l'historique** : limiter la table (ex. 5000 entrées ou 1 an) avec purge, plutôt qu'une lecture limitée à 1000 lignes.
- **Suppression** : supprimer aussi le mémo audio associé ; « supprimer toutes les données » doit être complet et testé.
- **Chiffrement** : option de sauvegarde chiffrée (mot de passe) si l'on veut exporter des données sensibles ; sinon documenter que le JSON est en clair.

## 6. Interface et design

- **Réduire la charge des réglages** : beaucoup d'options sont utiles mais noient l'utilisateur. Proposer des valeurs par défaut intelligentes et un écran « Avancé » repliable ; garder en première ligne : langue, voix, mode de livraison par défaut, son, thème, permissions/diagnostic.
- **Onboarding** en 3 étapes (langue, permissions, modèle si écoute en arrière-plan), avec possibilité de le revoir.
- **Écran Accueil** : conserver le bouton micro central, ajouter un historique visuel de la conversation, rendre les puces de création rapide personnalisables, meilleur retour pendant l'écoute (niveau audio) et en cas d'erreur.
- **Écran Rappels** : gestes (glisser pour terminer/snooze), regroupement par jour, édition rapide de l'heure, affichage clair du « prochain rappel ».
- **Écran Appel** : respecter les règles des écrans plein écran, proposer une option « sonnerie personnalisée », accessibilité.
- **Accessibilité** : TalkBack (libellés de tous les boutons-icônes), contrastes, taille de police, support RTL arabe complet (vérifier les mises en page), cibles tactiles ≥ 48 dp.
- **Traductions** : quelques chaînes françaises restent identiques à l'anglais (`diag_mic`, `diag_notifications`, `engine_system`, `minutes_short`, `mode_notification`, `ok`, `stream_notification`, `conversation`) ; les revoir.
- **Material 3** : dynamique déjà présente ; ajouter les couleurs d'état (erreur/succès) et un thème sombre vérifié écran par écran.

## 7. Nouvelles fonctionnalités candidates

Classées par valeur/effort :

1. **Widget d'écran d'accueil (Glance)** : prochain rappel + bouton micro.
2. **Rappels « insistants »** : sonnerie répétée jusqu'à acquittement, délai de grâce, mode réveil.
3. **Snooze contextuel** : « dans 10 min », « ce soir », « demain matin » sur la notification et à la voix.
4. **Fin de récurrence** : « tous les jours jusqu'au 31 décembre », nombre d'occurrences.
5. **Export iCalendar (`.ics`)** et import de rappels depuis un fichier texte ou ICS.
6. **Listes / catégories** de rappels et filtres par couleur, si l'app grandit.
7. **Statistiques simples** (rappels terminés vs manqués) — local uniquement.
8. **Modèles Vosk supplémentaires** (autres langues) avec la même infrastructure, ou modèles « grammar » pour le mot-clé.
9. **Sauvegarde automatique locale** (export périodique dans un dossier choisi via SAF) avec rotation.
10. **Mode démo / données d'exemple** pour tester sans créer de vrais rappels.

## 8. Qualité, CI et distribution

- **GitHub Actions** : job de build debug + tests unitaires (JVM) et instrumentés éventuellement ; lint ; vérification que le projet compile avec le SDK 35.
- **Tests prioritaires** : `core/time` (DST, mois de 28/29/30/31 jours, intervalles, fuseaux), `core/nlp` (corpus golden), sauvegarde (v1 → v2), DAO (requêtes et index), formateur de messages (styles et élisions).
- **Distribution** : décider du `applicationId` (voir `docs/06`) et de la stratégie de signature. Pour une distribution Play, justifier `USE_EXACT_ALARM` ou basculer sur une demande `SCHEDULE_EXACT_ALARM` expliquée à l'utilisateur.
- **Documentation vivante** : garder `docs/` à jour au fil de la réécriture ; ajouter un court `CHANGELOG.md`.

## 9. Décisions à prendre avant de coder

1. **Réécriture propre (A)** ou reconstruction fidèle (B) ?
2. **`applicationId`** : conserver `com.ami.assistant` (réinstallation nécessaire) ou nouveau nom (coexistence avec l'ancienne app) ?
3. **Périmètre de la première version** : parité fonctionnelle complète avant toute nouveauté, ou livrer d'abord le socle (rappels + notifications + saisie clavier + 3 langues) puis la voix et l'écoute en arrière-plan dans un second temps ?
4. **Design** : reprendre l'UI actuelle à l'identique ou en profiter pour simplifier les réglages et l'accueil ?
5. **Données existantes** : l'utilisateur a-t-il des rappels à conserver (export JSON préalable) et/ou le keystore d'origine ?

## 10. Première itération suggérée (ordre de travail)

1. Squelette Gradle + thème + ressources + CI.
2. `core/model` + `core/time` + tests des occurrences.
3. `core/data` (Room, DataStore, dépôt, sauvegarde JSON compatible v1).
4. `core/nlp` : extraction de la tâche/date/heure en FR puis EN puis AR, machine à états, tests golden.
5. Planification + notifications + écran Rappels minimal.
6. Écran Accueil (clavier d'abord), réglages essentiels, diagnostic.
7. Voix : Vosk + TTS + mémo, puis mot-clé en arrière-plan.
8. Écrans d'alerte et d'appel, tuile, raccourcis, widget.
9. Passe d'accessibilité, de design et de fiabilité constructeur.
