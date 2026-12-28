# Localization

## Interface strings

The English resources in `app/src/main/res/values/strings.xml` are the source of truth.
Every user-visible static label and message should be read with Compose's
`stringResource()`; count-dependent text should use `pluralStringResource()`.
The Russian equivalents live in `app/src/main/res/values-ru/strings.xml`.

Do not translate individual English words in isolation. Add a resource for the
whole phrase or sentence, preserve all format placeholders (for example
`%1$s` and `%1$d`), and add the same resource ID to both locales. For domain
values such as optimizer sections, resolve a stable enum to a resource ID in
`ui/localization/UiText.kt`; do not store presentation text in the domain model.

Run the resource validator before committing:

```powershell
python tools/check_localization.py
```

CI runs the same check. It verifies resource ID parity, formatting placeholders,
and that every translated UAD package exists in the source database.

## UAD-ng package descriptions

Upstream community data remains unchanged in `packages_uad.json`.
Russian descriptions are a separate package-name-to-description overlay in
`packages_uad_ru.json`. This avoids editing or replacing the upstream
English text when the community database is updated. At runtime Prune selects
the Russian description only when the app locale is Russian and a translation
exists; otherwise it falls back to the original UAD-ng description.

The overlay can be generated locally with Argos Translate. The model is used
only by this developer tool: Prune does not load a translation model, require
network access, or send package descriptions to a translation service.

On Windows, using Python 3.11 is recommended because Argos documents 3.11 in
its test workflow and notes that native wheels can vary by platform:

```powershell
py -3.11 -m venv .venv-translations
.\.venv-translations\Scripts\python.exe -m pip install --upgrade pip argostranslate
.\.venv-translations\Scripts\python.exe tools\translate_uad.py --install-model
```

Generate translations, keeping existing reviewed entries:

```powershell
.\.venv-translations\Scripts\python.exe tools\translate_uad.py
python tools\check_localization.py
```

For a small trial run, use `--limit 20`. To regenerate existing translations,
use `--overwrite`. The generator caches repeated descriptions, preserves URLs,
inline code, Android package IDs, constants and complete command lines, and
skips entries when the model alters a protected token. Failed or missing
translations continue to display the original English description.

Machine translation is a first draft, not a guarantee of technical correctness.
Review safety-related descriptions and commands before shipping an updated
overlay. Do not translate package IDs, permission constants, shell commands,
URL targets, or upstream removal-tier codes.

## Updating the upstream database

Run `python tools/build_db.py` after updating `tools/uad_lists.json`.
That script rebuilds `packages_uad.json` and the curated rules. It does not
rewrite `packages_uad_ru.json`; existing Russian translations are preserved.
Then run `python tools/translate_uad.py` to translate only new package
descriptions, followed by `python tools/check_localization.py`.
