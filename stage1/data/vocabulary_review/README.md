# Vocabulary import audit — واژه جدید ۸۰۰.docx

## Scope and comparison
- Source document: user-supplied `واژه جدید ۸۰۰.docx` inside `واژه جدید ۸۰۰.zip`.
- 900 vocabulary rows were found after excluding four repeated header rows.
- All 900 rows contain 10 pipe-delimited fields; no field is blank.
- The 900 source headwords are unique after case/whitespace normalization.
- All 32 repository branches were enumerated and their recursive trees checked for vocabulary JSON assets.
- Current `main` contains 25 vocabulary JSON assets (`vocabulary_1000.json` and `vocabulary_additional_001.json` through `024.json`), totaling 5,359 records.
- Exact headword comparison across the main assets and distinct vocabulary blobs found 79 matches and 821 unmatched candidates.
- One alternate branch version of `vocabulary_1000.json` contains 3,000 records; it did not add further exact matches beyond the 79 already identified.
- Accent-insensitive possible duplicates (for example `cliché`, `façade`, `passé`) still require a dedicated check before release.

## Data-quality findings
- All 900 records have all 10 source fields populated.
- CEFR labels: 871 C1, 25 B2, 4 B1.
- 124 IPA strings start with `/` but lack a closing `/`; these are preserved unchanged in the review dataset.
- Likely headword spelling issues include `laborinth` (possibly intended `labyrinth`) and `plaintif` (possibly intended `plaintiff`). They have not been silently corrected.
- Persian glosses, General American IPA, pronunciation guides, examples and synonym/antonym pairs have not yet been independently checked against dictionary references. Therefore all unmatched records are held for editorial review.

## Integration notes
- `VocabularyData.kt` discovers every root asset matching `vocabulary_additional_###.json`; a correctly named file `vocabulary_additional_025.json` would be loaded automatically.
- The loader maps `meanings_fa`, `part_of_speech`, `ipa_us`, `pronunciation_guide_fa`, `cefr`, `definition_en`, `example_en`, `example_fa`, `synonyms_antonyms`, `word_family` and `collocations`.
- The new candidate dataset is intentionally stored outside `app/src/main/assets`, so it does not enter search, level browsing or Leitner practice before editorial approval.
- No production vocabulary asset or application source file has been changed in this audit commit.


## Exact matches found in repository branches
The following 79 source headwords already occur in at least one scanned vocabulary asset across the repository branches and were excluded from the pending candidate file:

`absurd, access, accommodate, acute, adverse, advocate, arbitrary, array, artifact, aspire, asset, awesome, bias, bizarre, compassion, component, compound, comprehensive, confront, controversial, cope, coup, criterion, debris, deem, depict, deploy, diversity, evaluate, exploit, fatal, genocide, genre, habitat, hostile, imminent, indigenous, inevitable, infamous, inherent, integral, irrelevant, jurisdiction, landmark, lethal, mandate, manifest, mentor, modify, mortality, motivate, obscure, obsess, originate, perceive, phenomenon, potential, rail, realm, rhetoric, roster, sanction, site, stereotype, surge, technology, terminate, therapy, tolerate, tradition, trend, ultimate, universal, viable, vulnerable, precedent, premise, prestigious, profound`
