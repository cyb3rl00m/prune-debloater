#!/usr/bin/env python3
"""Validate Android string resources and the UAD Russian overlay."""
from __future__ import annotations

import json
import re
import sys
import xml.etree.ElementTree as ET
from collections import Counter
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
EN_FILE = ROOT / "app" / "src" / "main" / "res" / "values" / "strings.xml"
RU_FILE = ROOT / "app" / "src" / "main" / "res" / "values-ru" / "strings.xml"
UAD_FILE = ROOT / "app" / "src" / "main" / "assets" / "packages_uad.json"
UAD_RU_FILE = ROOT / "app" / "src" / "main" / "assets" / "packages_uad_ru.json"
FORMAT_TOKEN = re.compile(r"%(?:\d+\$)?[sdif]")


def read_resources(path: Path) -> dict[str, tuple[str, object]]:
    root = ET.parse(path).getroot()
    resources: dict[str, tuple[str, object]] = {}
    for element in root:
        if element.tag not in {"string", "plurals"}:
            continue
        name = element.attrib.get("name")
        if not name:
            raise ValueError(f"{path}: resource without a name")
        if name in resources:
            raise ValueError(f"{path}: duplicate resource name {name}")
        if element.tag == "string":
            resources[name] = ("string", "".join(element.itertext()))
        else:
            quantities: dict[str, str] = {}
            for item in element.findall("item"):
                quantity = item.attrib.get("quantity")
                if not quantity or quantity in quantities:
                    raise ValueError(f"{path}: invalid plural item in {name}")
                quantities[quantity] = "".join(item.itertext())
            if not quantities:
                raise ValueError(f"{path}: plural {name} has no items")
            resources[name] = ("plurals", quantities)
    return resources


def tokens(value: str) -> Counter[str]:
    return Counter(FORMAT_TOKEN.findall(value))


def validate_resources() -> int:
    english = read_resources(EN_FILE)
    russian = read_resources(RU_FILE)
    errors: list[str] = []

    for name in sorted(english.keys() - russian.keys()):
        errors.append(f"Missing Russian resource: {name}")
    for name in sorted(russian.keys() - english.keys()):
        errors.append(f"Russian-only resource: {name}")

    for name in sorted(english.keys() & russian.keys()):
        en_type, en_value = english[name]
        ru_type, ru_value = russian[name]
        if en_type != ru_type:
            errors.append(f"{name}: resource type differs ({en_type} / {ru_type})")
            continue
        if en_type == "string":
            if not isinstance(ru_value, str) or not ru_value.strip():
                errors.append(f"{name}: empty Russian translation")
            elif tokens(en_value) != tokens(ru_value):
                errors.append(f"{name}: formatting placeholders differ")
        else:
            assert isinstance(en_value, dict) and isinstance(ru_value, dict)
            en_reference = en_value.get("other") or next(iter(en_value.values()))
            expected = tokens(en_reference)
            if not ru_value:
                errors.append(f"{name}: no Russian plural forms")
            for quantity, text in ru_value.items():
                if not text.strip():
                    errors.append(f"{name}/{quantity}: empty Russian plural")
                elif tokens(text) != expected:
                    errors.append(f"{name}/{quantity}: formatting placeholders differ")

    if errors:
        for error in errors:
            print(f"ERROR: {error}", file=sys.stderr)
        return len(errors)

    print(
        f"Android resources: {len(english)} English and Russian resource IDs match; "
        "format placeholders are valid."
    )
    return 0


def validate_uad_overlay() -> int:
    source = json.loads(UAD_FILE.read_text(encoding="utf-8"))
    russian = json.loads(UAD_RU_FILE.read_text(encoding="utf-8")) if UAD_RU_FILE.exists() else {}
    if not isinstance(source, dict) or not isinstance(russian, dict):
        print("ERROR: UAD databases must be JSON objects.", file=sys.stderr)
        return 1

    errors = []
    for package_name, description in russian.items():
        if package_name not in source:
            errors.append(f"Russian UAD entry has no source package: {package_name}")
        elif not isinstance(description, str) or not description.strip():
            errors.append(f"Empty Russian UAD description: {package_name}")

    if errors:
        for error in errors:
            print(f"ERROR: {error}", file=sys.stderr)
        return len(errors)

    described = sum(
        1 for entry in source.values()
        if isinstance(entry, dict) and isinstance(entry.get("d"), str) and entry["d"].strip()
    )
    print(
        f"UAD descriptions: {len(russian)}/{described} have a Russian overlay "
        f"({(100 * len(russian) / described):.1f}% coverage)."
    )
    return 0


def main() -> int:
    errors = validate_resources()
    errors += validate_uad_overlay()
    return 1 if errors else 0


if __name__ == "__main__":
    try:
        raise SystemExit(main())
    except Exception as error:
        print(f"ERROR: {error}", file=sys.stderr)
        raise SystemExit(1)
