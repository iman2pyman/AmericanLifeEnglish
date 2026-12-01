#!/usr/bin/env python3
"""Validate structure and integrity of additional vocabulary JSON assets."""
import json
import re
import sys
import unicodedata
from pathlib import Path

ASSET_DIR = Path(__file__).resolve().parents[1] / "app" / "src" / "main" / "assets"
REQUIRED = ("word", "meanings_fa", "part_of_speech", "ipa_us",
            "cefr", "definition_en", "example_en", "example_fa",
            "synonyms_antonyms")
REQUIRED_WITH_PRONUNCIATION = REQUIRED + ("pronunciation_guide_fa",)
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
        # Older assets use a top-level JSON array; newer assets wrap records in {"words": [...]}.
        legacy_format = isinstance(payload, list)
        if legacy_format:
            words = payload
            # Legacy packs do not consistently populate synonym fields.
            required_fields = tuple(field for field in REQUIRED if field != "synonyms_antonyms")
        elif isinstance(payload, dict) and isinstance(payload.get("words"), list):
            words = payload["words"]
            required_fields = REQUIRED_WITH_PRONUNCIATION
        else:
            errors.append(f"{path.name}: expected a JSON array or an object containing a 'words' array")
            continue
        seen = {}
        for number, item in enumerate(words, 1):
            prefix = f"{path.name}: record {number}"
            if not isinstance(item, dict):
                errors.append(f"{prefix}: record must be an object")
                continue
            for field in required_fields:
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
            if isinstance(cefr, str):
                if legacy_format:
                    if not set(re.findall(r"\\b(?:A1|A2|B1|B2|C1|C2)\\b", cefr)).issubset(VALID_CEFR) or not re.search(r"\\b(?:A1|A2|B1|B2|C1|C2)\\b", cefr):
                        errors.append(f"{prefix}: invalid CEFR '{cefr}'")
                elif cefr not in VALID_CEFR:
                    errors.append(f"{prefix}: invalid CEFR '{cefr}'")
            ipa = item.get("ipa_us")
            if isinstance(ipa, str) and ipa.strip():
                if legacy_format:
                    if not re.search(r"/[^/]+/", ipa):
                        errors.append(f"{prefix}: IPA lacks a slash-delimited transcription: {ipa!r}")
                elif len(ipa) < 3 or not (ipa.startswith("/") and ipa.endswith("/")):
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
