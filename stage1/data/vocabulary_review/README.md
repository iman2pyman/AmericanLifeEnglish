# Vocabulary import audit — واژه جدید ۸۰۰.docx

## Scope and comparison
- Source document: user-supplied `واژه جدید ۸۰۰.docx` inside `واژه جدید ۸۰۰.zip`.
- 900 vocabulary rows were found after excluding four repeated header rows.
- All 900 rows contain 10 pipe-delimited fields; no field is blank.
- The 900 source headwords are unique after case/whitespace normalization.
- All 41 repository branches were enumerated; every recursive Git tree completed without truncation.
- Current `main` before this import contained 25 vocabulary JSON assets and 5,359 raw records.
- Exact headword comparison against vocabulary assets across all scanned branches found 79 matches and 821 unmatched candidates.
- 816 candidates were added to the app asset `vocabulary_additional_025.json`.
- Five candidates remain held out: `cliché`, `façade`, and `passé` (possible accent-insensitive duplicates), plus `laborinth` and `plaintif` (possible headword misspellings).
- After import, `main` has 26 production vocabulary JSON assets and 6,175 raw vocabulary records (5,359 + 816). This is a raw record count, not a de-duplicated unique-word count.

## Data-quality findings
- All 900 source records have all 10 source fields populated.
- Source CEFR labels: 871 C1, 25 B2, 4 B1.
- 112 source IPA strings lacked a closing slash. In the production copy only, the missing trailing delimiter was appended; phonetic content was not altered.
- The five held-out words listed above remain in the candidate review dataset and were not added to the production asset.
- Persian glosses, General American IPA values, pronunciation guides, examples, and synonym/antonym pairs have not been independently checked against dictionary references. Imported records therefore retain `ready_flag: false` and `imported_pending_editorial_review` status. This status is metadata; the app loader currently loads records from the numbered asset files.

## Integration notes
- `VocabularyData.kt` discovers every root asset matching `vocabulary_additional_###.json`; `vocabulary_additional_025.json` is therefore loaded automatically.
- The loader maps `meanings_fa`, `part_of_speech`, `ipa_us`, `pronunciation_guide_fa`, `cefr`, `definition_en`, `example_en`, `example_fa`, `synonyms_antonyms`, `word_family` and `collocations`.
- Because the new file is in `app/src/main/assets`, its 816 records enter the app's normal vocabulary loading path, including search, CEFR browsing, and practice/review flows that consume `loadVocabulary()`.
- No application source code was changed in this import. A local Android build/test has not yet been run.

## Exact matches
The 79 source headwords already found in at least one scanned repository vocabulary asset were excluded from the pending candidate file:

`absurd, access, accommodate, acute, adverse, advocate, arbitrary, array, artifact, aspire, asset, awesome, bias, bizarre, compassion, component, compound, comprehensive, confront, controversial, cope, coup, criterion, debris, deem, depict, deploy, diversity, evaluate, exploit, fatal, genocide, genre, habitat, hostile, imminent, indigenous, inevitable, infamous, inherent, integral, irrelevant, jurisdiction, landmark, lethal, mandate, manifest, mentor, modify, mortality, motivate, obscure, obsess, originate, perceive, phenomenon, potential, rail, realm, rhetoric, roster, sanction, site, stereotype, surge, technology, terminate, therapy, tolerate, tradition, trend, ultimate, universal, viable, vulnerable, precedent, premise, prestigious, profound`
