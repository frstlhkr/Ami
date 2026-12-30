# Ami 2.2.0 — refonte visuelle « premium », identité de marque et 3 langues

Version : `2.2.0` (versionCode 6), même `applicationId` `com.ami.assistant`, même clé de release que 2.0.1 / 2.1.0 (mise à jour directe possible).

## Identité

- **Icône adaptative** : bulle de dialogue souriante corail sur dégradé violet royal, avec reflets, éclat et variante monochrome (thèmes à icônes teintées Android 13+). Décline `ic_launcher`, `ic_launcher_foreground`, `ic_launcher_background`, `ic_launcher_monochrome`, icône de notification et tuile rapide.
- **Écran de démarrage** : fond dégradé violet de marque (clair et sombre).
- **Typographie** : Plus Jakarta Sans embarquée (Regular → ExtraBold), appliquée à toute la hiérarchie Material 3.
- **Palette** : violet royal `#6C5CE7`, corail `#FF7A59`, menthe `#1FB58F`, ambre `#FFA94D`, papier lavande `#F7F5FC`, encre `#1B1638`, avec une variante sombre complète. Les couleurs dynamiques Material You restent disponibles mais sont **désactivées par défaut** pour préserver l'identité Ami.

## Design system

`ui/theme/Theme.kt` (tokens, formes, typographie), `ui/components/Common.kt` (AmiCard, BrandMark, StatTile, IconBadge, réglages, en-têtes), `Format.kt` (dates, modes de livraison, icônes), `I18n.kt` (dictionnaire FR → EN/AR intégré, 284 entrées, RTL).

## Écrans

- **Accueil** : salutation et date, pastille d'écoute, carte « Prochain rappel » en dégradé avec compte à rebours, trois tuiles (aujourd'hui / à venir / à traiter), panneau Assistant (statut animé, conversation, suggestions, micro à ondes, composeur, mémo vocal), aperçu « À venir ».
- **Rappels** : recherche, filtres (Tous, Aujourd'hui, Récurrents, Mémos), section « À traiter », liste groupée par jour, éditeur en feuille basse (texte, date, heure, répétition, intervalle, jours de semaine, jour du mois, livraison).
- **Historique** : journal groupé par jour, statistiques, effacement.
- **Réglages** : hub + sous-écrans avec retour système — Réveil vocal, Voix et langue, Livraison et périodes (sélecteurs d'heure), Mémo vocal, Apparence (aperçus de thème), Diagnostic et fiabilité, Données et confidentialité, À propos (revoir l'introduction, export/import JSON, effacement).
- **Alerte** : dégradé, anneaux animés, lecture du mémo ou TTS, répétition, snooze, mode appel plein écran.
- **Bienvenue** : 3 pages (présentation, autorisations réelles, écoute) avec choix de langue.

## Langues et RTL

- Français, English, العربية pour toute l'interface (`UiLang` + `CompositionLocalProvider(LocalLayoutDirection)`), en plus des parseurs et du TTS.
- Langue par défaut déduite de la langue de l'appareil au premier lancement.

## Corrections

- L'indicateur « Ami vous répond… » s'arrête à la fin réelle de la synthèse vocale (`TtsManager.onDone`).
- Bornes snooze (1–240 min) et répétition vocale (1–3).
- Retour système dans les sous-écrans de réglages.
- Annulation possible de la question « quand ? » après un mémo vocal.
- `dynamicColor` désactivé par défaut pour conserver la palette Ami.

## Compatibilité

- Base Room v2 (colonne `audioPath`), sauvegardes JSON compatibles 1.x.
- Mise à jour directe depuis 2.0.1 / 2.1.0 (même clé de signature).
