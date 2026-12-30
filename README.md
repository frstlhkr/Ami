# Ami — assistant vocal de rappels (Android)

> Reconstruction documentaire de l'application **Ami** (`com.ami.assistant`, version 1.1.0, versionCode 2) à partir de l'APK `Ami-1.1.0-release.apk`, pour reprendre le développement proprement.

## État du dépôt

> **Mise à jour — Ami 2.2.0** : l'application est entièrement réécrite en Kotlin / Jetpack Compose (`app/`), compilée par GitHub Actions et publiée en Release GitHub. La 2.2.0 apporte une identité de marque complète (icône adaptative bulle souriante corail sur violet, police Plus Jakarta Sans embarquée, écran de démarrage), un design system premium, des écrans repensés (accueil, rappels, historique, réglages en hub, alerte, bienvenue) et une interface FR / EN / AR avec RTL. Toutes les fonctions restaurées de la 1.x sont conservées : mémo vocal, parseur arabe, styles de messages, périodes par défaut, récurrences complètes, sauvegarde JSON. Détails : [docs/08-version-2.2.md](docs/08-version-2.2.md) et [docs/07-version-2.md](docs/07-version-2.md). Les sections ci-dessous décrivent l'analyse de la 1.1.0 d'origine.

Ce dépôt contient :

- une **documentation complète** du fonctionnement de l'application d'origine (architecture, base de données, planification, livraison, voix, compréhension du langage, écrans, réglages, sauvegarde, limites) ;
- les **ressources de référence** extraites de l'APK (manifeste, chaînes EN/FR/AR, icônes/vecteurs, règles de sauvegarde) ;
- le **code décompilé de référence** (sortie jadx, non compilable en l'état) pour les paquets applicatifs ;
- les **chaînes de l'application** dans un format exploitable (`design/app_strings.json` et `.csv`) ;
- une **feuille de route** de refonte et d'évolutions.

Le projet Gradle compilable se trouve dans `app/` (Kotlin 2.0.20, AGP 8.6.1, Compose 1.7.3 / Material 3, Room 2.6.1, minSdk 26, targetSdk 35). Le workflow `.github/workflows/build.yml` lance les tests unitaires, construit l'APK release signé et publie la Release sur les tags `v*`.

## Ce que fait Ami

Ami est une application Android de rappels **hors ligne, sans compte ni clé API**, pilotée à la voix et à l'écrit, en **anglais, français et arabe** :

- **Créer des rappels à la voix ou au clavier** : « rappelle-moi d'appeler maman à 18 h », « dans 10 minutes », « tous les lundis à 8 h », « le 1er de chaque mois », « ce soir », etc. Le texte est analysé localement par des parseurs de langue dédiés (pas de LLM, pas de réseau).
- **Intents reconnus** : créer, confirmer/annuler un brouillon en attente, annuler le dernier rappel, reporter (replanifier), lister, snooze, ou choisir le mode de livraison.
- **Récurrences** : unique, quotidienne, hebdomadaire (jours de la semaine), mensuelle (jour du mois), annuelle, avec intervalle.
- **Trois modes de livraison** :
  - `SPOKEN` : notification + écran plein écran + synthèse vocale (TTS) ;
  - `CALL` : faux appel entrant plein écran avec voix, boutons répondre / refuser / répéter / snooze ;
  - `NOTIFICATION` : notification simple avec actions Terminé / Snooze / Ignorer.
- **Mémo vocal** : enregistre un mémo audio (`.m4a`) et le rattache à un rappel pour le lire au déclenchement.
- **Activation par mot-clé en arrière-plan** (« hey ami », « salut ami », phrase configurable) via Vosk hors ligne, avec service de premier plan et notification permanente.
- **Reconnaissance vocale** : Vosk hors ligne (4 modèles téléchargeables ou importables), reconnaissance Android système (si disponible hors ligne), ou saisie vocale du clavier système ; TTS avec voix/volet/débit/volume par langue.
- **Interface Jetpack Compose Material 3** : accueil conversationnel, rappels (filtres, recherche, « à traiter »), historique (1000 derniers événements), réglages très complets, thème clair/sombre/système + couleurs dynamiques.
- **Diagnostic et aide à la fiabilité** : vérifications de permissions, alarmes exactes, plein écran, optimisation batterie, TTS, reconnaissance, nombre d'alarmes actives, conseils par constructeur, ré-armement manuel.
- **Sauvegarde/restauration JSON** des rappels via le sélecteur de fichiers, **suppression de toutes les données**, rapport d'erreur partageable.

## Documents

| Document | Contenu |
| --- | --- |
| [docs/01-architecture.md](docs/01-architecture.md) | Vue d'ensemble, composants, couches, stack et versions |
| [docs/02-donnees-et-stockage.md](docs/02-donnees-et-stockage.md) | Schéma Room exact, modèles, énumérations, préférences DataStore, format de sauvegarde |
| [docs/03-rappels-et-livraison.md](docs/03-rappels-et-livraison.md) | Cycle de vie d'un rappel, calcul des occurrences, alarmes, notifications, modes de livraison, actions |
| [docs/04-voix-et-comprehension.md](docs/04-voix-et-comprehension.md) | Mot-clé, modèles Vosk, moteurs de reconnaissance, TTS, mémo vocal, parseurs EN/FR/AR, intents |
| [docs/05-ui-reglages-diagnostic.md](docs/05-ui-reglages-diagnostic.md) | Écrans, navigation, réglages, diagnostic, tuile et raccourcis |
| [docs/06-limites-et-reecriture.md](docs/06-limites-et-reecriture.md) | Permissions, vie privée, limites connues, notes de reconstruction et de signature |
| [docs/roadmap.md](docs/roadmap.md) | Propositions de refonte et d'évolutions fonctionnelles et de design |
| [design/](design/) | 323 chaînes applicatives EN/FR/AR (JSON + CSV) |
| [reference/](reference/) | Manifeste, ressources, code décompilé de référence |

## Arborescence

```
.
├── README.md
├── docs/                  # analyse fonctionnelle et technique (français)
├── design/                # chaînes de l'app (extraction des ressources)
└── reference/
    ├── AndroidManifest.xml
    ├── resources/         # strings, couleurs, thème, icônes, règles de backup
    ├── decompiled/        # paquets applicatifs décompilés (jadx)
    └── decompiled-full.zip# arbre jadx complet (4666 fichiers)
```

## Limites de la reconstruction

- Le code de `reference/decompiled/` est une **sortie brute de jadx** (1.5.1) : identifiants obfusqués par R8, paquets mélangeant des utilitaires sans rapport, et **17 fichiers contiennent des méthodes non décompilées** (`Method dump skipped`). Les comportements concernés sont documentés comme « déduits » ou « non confirmés ».
- L'APK est **signé avec une clé absente du dépôt**. Une reconstruction avec le même `applicationId` ne pourra pas mettre à jour une installation existante (Android refuse une mise à jour signée par une autre clé) ; il faudra soit une nouvelle installation, soit une nouvelle clé assumée.
- Aucun projet Gradle n'a encore été généré ni compilé ici (pas de SDK Android ni de Gradle dans l'environnement d'analyse).
- Le ZIP jadx complet est fourni car les paquets obfusqués (ex. `O3`, `r2`, `U`) contiennent des utilitaires applicatifs mélangés à des bibliothèques.

## Prochaines étapes proposées

1. Choisir la stratégie : **réécriture Kotlin/Compose propre** (recommandée) ou reconstruction au plus près de l'existant.
2. Poser le squelette Gradle (Kotlin 2.0.20, AGP 8.6.1, Compose 1.7.3 / Material 3 1.3.0, Room 2.6.1, DataStore 1.1.1, minSdk 26, targetSdk 35) et un premier module testable.
3. Extraire les parseurs EN/FR/AR dans des modules purs Kotlin avec tests unitaires (c'est le cœur métier le plus fragile).
4. Décider du sort des fonctions à simplifier ou ajouter : voir [docs/roadmap.md](docs/roadmap.md).
