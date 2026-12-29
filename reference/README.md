# Référence — extraite de `Ami-1.1.0-release.apk`

> ⚠️ **Ce dossier est une référence en lecture seule, pas du code source compilable.** Les fichiers Java sont une sortie brute de jadx 1.5.1 sur un APK obfusqué par R8 : identifiants renommés, paquets mélangés, méthodes non décompilées. Il sert de spécification de secours, à ne pas copier tel quel dans le futur projet.

## Contenu

| Chemin | Description |
| --- | --- |
| `AndroidManifest.xml` | Manifeste décodé (Apktool 2.11.1) |
| `resources/values/strings.xml` | Chaînes par défaut (anglais) |
| `resources/values-fr/strings.xml`, `resources/values-ar/strings.xml` | Traductions |
| `resources/values/colors.xml` | Couleurs (`ami_teal`, `ami_background`, …) |
| `resources/values/theme_ami_snippet.xml` | Définition de `Theme.Ami` extraite de `styles.xml` |
| `resources/drawable/*.xml` | Icônes vectorielles (lanceur, notification, tuile, raccourcis) |
| `resources/mipmap-anydpi/ic_launcher.xml` | Icône adaptative |
| `resources/xml/*.xml` | `locales_config`, `backup_rules`, `data_extraction_rules` |
| `decompiled/com/ami/assistant/` | Points d'entrée réels de l'app : `AmiApp`, `ui`, `alarm`, `delivery`, `voice`, `data` |
| `decompiled/{n2,o2,p2,q2,r2,s2,t2,u2,v2,w2,y2}/` | Paquets contenant la logique applicative (voir `docs/01-architecture.md`) |
| `decompiled-full.zip` | Arbre jadx complet (4666 fichiers) pour retrouver les utilitaires mélangés par R8 (`O3`, `U`, `r2`, callbacks Compose, etc.) |

## Comment lire `decompiled/`

| Nom obfusqué | Rôle utile |
| --- | --- |
| `p2.e` | Entité `Reminder` |
| `p2.C1225a` | Entité `History` |
| `p2.b` / `p2.m` / `p2.o` / `p2.p` | Modèle, clés et lecture/écriture des réglages DataStore |
| `U.g` | DDL Room (`H`), DAO et callbacks |
| `s2.r` | Dépôt (planification, déclenchement, snooze, reprise, sauvegarde) — beaucoup de méthodes non décompilées |
| `o2.c` | AlarmManager ; `o2.a` réception FIRE ; `o2.e` actions ; `o2.f` événements système |
| `r2.C1304c` | Notifications, canaux, identifiants, plein écran, messages |
| `r2.F` | Helpers de date/heure (`y` occurrence suivante, `r` résolution locale, `w`) |
| `u2.K` / `u2.J` / `u2.C1423d` | Parseurs français / anglais / arabe |
| `u2.O` / `r2.AbstractC1305d` | Style des messages (`FRIENDLY`/`SHORT`/`CUSTOM`) |
| `u2.f0` | Comparaison floue du mot-clé |
| `u2.C1442x`, `C1440v`, `C1441w`, `r`, `C1437s`, `C1438t`, `C1439u` | États de la conversation |
| `q2.C1234a`, `com/ami/assistant/data/backup/*` | Export/import JSON |
| `y2.AbstractC1750p`, `y2.C1753t`, `y2.J`, `y2.M`, `y2.C1734A` | Modèles Vosk, TTS, mémo, reconnaisseur système |
| `v2.q0` et `v2.*` | ViewModels ; `v2.i0`/`v2.k0` export/import ; `v2.a0` rapports d'erreur |
| `w2.*` | Écrans Compose |

## Méthodes non décompilées

Les fichiers suivants contiennent au moins une méthode remplacée par `throw new UnsupportedOperationException("Method dump skipped…")` ou `"Method decompiled not: …"` :

`com/ami/assistant/voice/WakeWordService.java`, `o2/f.java`, `p2/p.java`, `r2/C1304c.java`, `r2/F.java`, `r2/p.java`, `r2/w.java`, `r2/G.java`, `s2/r.java`, `u2/c0.java`, `u2/C1434o.java`, `v2/C1507z.java`, `v2/C1502u.java`, `w2/C1623s0.java`, `y2/J.java`, `y2/L.java`, `n2/C1115c.java`.

Pour un doute précis, utiliser le bytecode (smali via `baksmali`/`apktool d`) ou tester l'APK d'origine sur un appareil.

## Provenance

- APK source : `/storage/emulated/0/Download/Ami-1.1.0-release.apk` (non modifié ; version 1.1.0, versionCode 2, `com.ami.assistant`).
- Outils : jadx 1.5.1, Apktool 2.11.1.
- Aucune ressource n'a été inventée ; les seules créations sont les documents d'analyse et les fichiers `design/*`.
