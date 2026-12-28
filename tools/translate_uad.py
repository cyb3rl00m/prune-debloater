#!/usr/bin/env python3
"""Generate the Russian UAD-ng description overlay using a local Argos model.

The application itself does not run machine translation and sends no package data
anywhere. Translation happens on the developer's computer; the generated JSON is
then bundled as app/src/main/assets/packages_uad_ru.json.

Install:
    python -m pip install argostranslate
    python tools/translate_uad.py --install-model

Generate/update:
    python tools/translate_uad.py

Existing translations are kept. Use --overwrite to regenerate them.
"""
from __future__ import annotations

import argparse
import json
import re
import sys
import tempfile
from pathlib import Path
from typing import Callable

ROOT = Path(__file__).resolve().parents[1]
DEFAULT_INPUT = ROOT / "app" / "src" / "main" / "assets" / "packages_uad.json"
DEFAULT_OUTPUT = ROOT / "app" / "src" / "main" / "assets" / "packages_uad_ru.json"

# Do not let a machine-translation model rewrite commands, package identifiers,
# links or inline code. The tokens are restored verbatim after translation.
PROTECTED_PATTERN = re.compile(
    r"https?://[^\s)>\]]+"
    r"|\x60[^\x60]+\x60"
    r"|(?m:^\s*(?:adb|pm|cmd|dumpsys|settings|su)\b[^\n]*)"
    r"|\b[A-Za-z][A-Za-z0-9_]*(?:\.[A-Za-z0-9_]+){2,}\b"
    r"|\b[A-Z][A-Z0-9_]{3,}\b"
)


def install_model() -> None:
    try:
        import argostranslate.package
    except ImportError as exc:
        raise RuntimeError(
            "Argos Translate could not be imported. "
            f"Underlying import error: {exc}. "
            "Check the Python environment and native dependencies."
        ) from exc

    print("Updating the Argos model index…", flush=True)
    argostranslate.package.update_package_index()
    packages = argostranslate.package.get_available_packages()
    candidates = [
        package for package in packages
        if package.from_code == "en" and package.to_code == "ru"
    ]
    if not candidates:
        raise RuntimeError(
            "No direct English → Russian model is listed. Check the Argos package index."
        )
    # Use the first direct English → Russian model returned by the Argos index.
    package = candidates[0]
    print(f"Downloading and installing {package}…", flush=True)
    argostranslate.package.install_from_path(package.download())
    print("English → Russian model installed.", flush=True)


def get_translator() -> Callable[[str], str]:
    try:
        import argostranslate.translate
    except ImportError as exc:
        raise RuntimeError(
            "Argos Translate could not be imported. "
            f"Underlying import error: {exc}. "
            "Check the Python environment and native dependencies."
        ) from exc

    english = argostranslate.translate.get_language_from_code("en")
    russian = argostranslate.translate.get_language_from_code("ru")
    if english is None or russian is None:
        raise RuntimeError("English or Russian language data is not installed.")
    translation = english.get_translation(russian)
    if translation is None:
        raise RuntimeError(
            "No English → Russian model is installed. Run: "
            "python tools/translate_uad.py --install-model"
        )
    return translation.translate


def protect(text: str) -> tuple[str, dict[str, str]]:
    replacements: dict[str, str] = {}
    result = text
    token_index = 0

    def replace(match: re.Match[str]) -> str:
        nonlocal token_index
        value = match.group(0)
        token = f"ZXQPRUNEPROTECTED{token_index:05d}QXZ"
        token_index += 1
        replacements[token] = value
        return token

    # A single substitution pass is important: generated placeholder tokens
    # must never be scanned again by the uppercase-constant matcher.
    result = PROTECTED_PATTERN.sub(replace, text)

    return result, replacements


def translate_description(text: str, translate: Callable[[str], str]) -> str:
    protected, replacements = protect(text)
    translated = translate(protected)
    missing = [token for token in replacements if token not in translated]
    if missing:
        raise ValueError(
            "The model changed protected technical tokens; source text was retained."
        )
    for token, original in replacements.items():
        translated = translated.replace(token, original)
    return translated.strip()


def load_json(path: Path, default: object) -> object:
    if not path.exists():
        return default
    return json.loads(path.read_text(encoding="utf-8"))


def main() -> int:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--input", type=Path, default=DEFAULT_INPUT)
    parser.add_argument("--output", type=Path, default=DEFAULT_OUTPUT)
    parser.add_argument("--install-model", action="store_true",
                        help="download and install the local English → Russian model")
    parser.add_argument("--overwrite", action="store_true",
                        help="replace existing translations instead of preserving them")
    parser.add_argument("--limit", type=int, default=0,
                        help="translate at most this many missing package descriptions (0 = all)")
    args = parser.parse_args()

    if args.install_model:
        install_model()
        print("Model setup complete. Run the script again without --install-model to translate descriptions.")
        return 0

    if not args.input.is_file():
        raise RuntimeError(f"Input database not found: {args.input}")

    source = load_json(args.input, {})
    if not isinstance(source, dict):
        raise RuntimeError("Input UAD database must be a JSON object.")

    existing = {} if args.overwrite else load_json(args.output, {})
    if not isinstance(existing, dict):
        raise RuntimeError("Existing Russian database must be a JSON object.")

    translate = get_translator()
    output: dict[str, str] = dict(existing)
    cache: dict[str, str] = {}
    pending = [
        (package_name, entry.get("d", "").strip())
        for package_name, entry in source.items()
        if isinstance(entry, dict)
        and isinstance(entry.get("d"), str)
        and entry["d"].strip()
        and (args.overwrite or not output.get(package_name))
    ]
    if args.limit > 0:
        pending = pending[:args.limit]

    described = sum(
        bool(isinstance(value, dict) and isinstance(value.get("d"), str) and value["d"].strip())
        for value in source.values()
    )
    print(f"Packages with descriptions: {described}", flush=True)
    print(f"Descriptions to translate: {len(pending)}", flush=True)

    translated_count = 0
    failed_count = 0
    for index, (package_name, original) in enumerate(pending, start=1):
        try:
            if original not in cache:
                cache[original] = translate_description(original, translate)
            output[package_name] = cache[original]
            translated_count += 1
        except Exception as exc:
            failed_count += 1
            print(f"[{index}/{len(pending)}] skipped {package_name}: {exc}", file=sys.stderr)

        if index % 50 == 0 or index == len(pending):
            print(
                f"Progress: {index}/{len(pending)} | "
                f"translated: {translated_count} | failed: {failed_count} | "
                f"unique texts cached: {len(cache)}",
                flush=True,
            )

    args.output.parent.mkdir(parents=True, exist_ok=True)
    with tempfile.NamedTemporaryFile(
        "w", encoding="utf-8", newline="\n",
        dir=args.output.parent, delete=False, suffix=".tmp"
    ) as handle:
        json.dump(output, handle, ensure_ascii=False, sort_keys=True, separators=(",", ":"))
        handle.write("\n")
        temporary = Path(handle.name)
    temporary.replace(args.output)

    print(f"Saved {len(output)} Russian descriptions to {args.output}", flush=True)
    if failed_count:
        print(
            f"{failed_count} descriptions were not translated and will fall back to English.",
            file=sys.stderr,
        )
        return 2
    return 0


if __name__ == "__main__":
    try:
        raise SystemExit(main())
    except Exception as error:
        print(f"ERROR: {error}", file=sys.stderr)
        raise SystemExit(1)
