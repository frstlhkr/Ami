# Chaînes de l'application

Extraction des chaînes applicatives des ressources de l'APK (hors chaînes techniques Material/AndroidX/JNA).

- `app_strings.json` : objet `{ clé: { "en": ..., "fr": ..., "ar": ... } }` (323 entrées).
- `app_strings.csv` : même contenu à plat, colonnes `key,en,fr,ar` (UTF-8, séparateur virgule).

Notes :

- La source est `reference/resources/values*/strings.xml` (défaut = anglais). Les textes multi-lignes (`privacy_statement`, `limitations_text`) contiennent des guillemets et des retours à la ligne.
- Toutes les clés applicatives ont une traduction FR et AR.
- Les clés techniques exclues : préfixes `m3c_`, `path_password*`, ainsi que `appbar_scrolling_view_behavior`, `default_error_message`, `jna_library_appname`.
- Pour ajouter des langues ou modifier les textes, éditer les `strings.xml` du futur projet Android et tenir ce dossier synchronisé (ou supprimer ce dossier au profit des ressources comme source unique).
- Quelques chaînes françaises sont identiques à l'anglais (à revoir) : `conversation`, `diag_mic`, `diag_notifications`, `engine_system`, `minutes_short`, `mode_notification`, `ok`, `stream_notification`.
