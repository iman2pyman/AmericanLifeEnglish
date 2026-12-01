#!/usr/bin/env python3
"""Validate structure and integrity of additional vocabulary JSON assets."""
import json
import sys
import unicodedata
from pathlib import Path

ASSET_DIR = Path(__file__).resolve().parents[1] / "app" / "src" / "main" / "assets"
REQUIRED = ("word", "meanings_fa", "part_of_speech", "ipa_us",
            "pronunciation_guide_fa", "cefr", "definition_en",
            "example_en", "example_fa", "synonyms_antonyms")
VALID_CEFR = {"A1", "A2", "B1", "B2", "C1", "C2"}

def normalize(word):
    return " ".join(unicodedata.normalize("NFKC", word).casefold().split())

def main():
    files = sorted(ASSET_DIR.glob("vocabulary_additional_*.json"))
    if not files:
        print("ERROR: no additional vocabulary assets found")
        return 1
    errors, total = [], 0
    for path in files:
        try:
            payload = json.loads(path.read_text(encoding="utf-8"))
        except (OSError, json.JSONDecodeError) as exc:
            errors.append(f"{path.name}: invalid JSON: {exc}")
            continue
        words = payload.get("words") if isinstance(payload, dict) else None
        if not isinstance(words, list):
            errors.append(f"{path.name}: 'words' must be an array")
            continue
        seen = {}
        for number, item in enumerate(words, 1):
            prefix = f"{path.name}: record {number}"
            if not isinstance(item, dict):
                errors.append(f"{prefix}: record must be an object")
                continue
            for field in REQUIRED:
                value = item.get(field)
                if not isinstance(value, str) or not value.strip():
                    errors.append(f"{prefix}: missing/empty '{field}'")
            word = item.get("word")
            if isinstance(word, str) and word.strip():
                key = normalize(word)
                if key in seen:
                    errors.append(f"{prefix}: duplicate '{word}' (record {seen[key]})")
                else:
                    seen[key] = number
            cefr = item.get("cefr")
            if isinstance(cefr, str) and cefr not in VALID_CEFR:
                errors.append(f"{prefix}: invalid CEFR '{cefr}'")
            ipa = item.get("ipa_us")
            if isinstance(ipa, str) and ipa.strip():
                if len(ipa) < 3 or not (ipa.startswith("/") and ipa.endswith("/")):
                    errors.append(f"{prefix}: IPA lacks /slash delimiters/: {ipa!r}")
        total += len(words)
        print(f"OK: {path.name}: {len(words)} records, {len(seen)} unique headwords")
    if errors:
        print("VALIDATION FAILED:")
        for error in errors:
            print("-", error)
        return 1
    print(f"PASS: {total} additional vocabulary records validated.")
    return 0

if __name__ == "__main__":
    sys.exit(main())
