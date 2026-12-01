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
- Persian glosses, General American IPA values, pronunciation guides, examples, and synonym/antonym pairs have not yet been comprehensively checked against dictionary references. The first-pass editorial review has now covered 120 of the 816 imported entries; all 120 are marked `partial_editorial_review`, and all remain `ready_flag: false`. The other 696 records retain `imported_pending_editorial_review`. No entry has final release approval. The first-pass work primarily refined Persian glosses, definitions, and example usage; pronunciation, CEFR placement, and lexical relations remain to be verified source-by-source. This status is metadata; the app loader currently loads records from the numbered asset files.

## Integration notes
- `VocabularyData.kt` discovers every root asset matching `vocabulary_additional_###.json`; `vocabulary_additional_025.json` is therefore loaded automatically.
- The loader maps `meanings_fa`, `part_of_speech`, `ipa_us`, `pronunciation_guide_fa`, `cefr`, `definition_en`, `example_en`, `example_fa`, `synonyms_antonyms`, `word_family` and `collocations`.
- Because the new file is in `app/src/main/assets`, its 816 records enter the app's normal vocabulary loading path, including search, CEFR browsing, and practice/review flows that consume `loadVocabulary()`.
- No application source code was changed for the vocabulary import. GitHub Actions debug APK build and vocabulary/unit-test checks were triggered after the vocabulary edits; see the run links in the repository Actions tab for their final results.

## Exact matches
The 79 source headwords already found in at least one scanned repository vocabulary asset were excluded from the pending candidate file:

`absurd, access, accommodate, acute, adverse, advocate, arbitrary, array, artifact, aspire, asset, awesome, bias, bizarre, compassion, component, compound, comprehensive, confront, controversial, cope, coup, criterion, debris, deem, depict, deploy, diversity, evaluate, exploit, fatal, genocide, genre, habitat, hostile, imminent, indigenous, inevitable, infamous, inherent, integral, irrelevant, jurisdiction, landmark, lethal, mandate, manifest, mentor, modify, mortality, motivate, obscure, obsess, originate, perceive, phenomenon, potential, rail, realm, rhetoric, roster, sanction, site, stereotype, surge, technology, terminate, therapy, tolerate, tradition, trend, ultimate, universal, viable, vulnerable, precedent, premise, prestigious, profound`


## Editorial review progress — 2026-12-01
- Structural checks on the new asset: 816 records, 816 unique normalized headwords, all 10 required fields populated, valid CEFR labels, and slash-delimited IPA strings.
- First-pass editorial review has covered 75 entries, in five batches. The reviewed headwords are:
  - Batch 1: `abhor`, `abjure`, `abortive`, `abound`, `abrogate`, `abstemious`, `accomplice`, `accost`, `acknowledged`, `acme`, `acrimonious`, `adamant`, `adherent`, `admonish`, `adroit`, `advent`.
  - Batch 2: `adversary`, `aegis`, `afflict`, `affluent`, `alacrity`, `allay`, `alleged`, `alleviate`, `allude`, `aloof`, `altruistic`, `ambiguous`, `ameliorate`, `amicable`.
  - Batch 3: `amnesty`, `amorous`, `analogous`, `anathema`, `annals`, `anomaly`, `anthropologist`, `antipathy`, `antiquated`, `antithesis`, `apathy`, `appalled`, `appellation`, `arbiter`, `archaic`.
  - Batch 4: `ardent`, `artifice`, `artless`, `ascend`, `ascertain`, `ascetic`, `asinine`, `asperity`, `aspirant`, `assiduous`, `astute`, `atrophy`, `attenuated`, `attest`, `atypical`.
  - Batch 5: `au courant`, `audacity`, `augment`, `austere`, `automaton`, `avarice`, `aversion`, `avid`, `badger`, `bagatelle`, `balk`, `banal`, `barometer`, `bedlam`, `begrudge`.
  - Batch 6: `belated`, `belittle`, `belligerent`, `benevolent`, `bereft`, `besiege`, `besmirch`, `bigot`, `blatant`, `bliss`, `blunt`, `bogus`, `bona fide`, `brash`, `brigand`.
  - Batch 7: `bristle`, `buff`, `bulwark`, `burgeon` (normalized from the inflected source form `burgeoned`), `cacophony`, `cajole`, `callous`, `callow`, `calumny`, `canard`, `candid`, `candor`, `capitulate`, `capricious`, `carnage`.
  - Batch 8: `castigate`, `catastrophic`, `caustic`, `celerity`, `cessation`, `chagrin`, `charisma`, `charlatan`, `chicanery`, `chimerical`, `clandestine`, `clique`, `coerce`, `cogent`, `cognizant`.
- All 75 are marked `partial_editorial_review`, not approved. The first-pass edits focused on meaning precision, Persian glosses, definitions, and example naturalness. General American IPA, Persian pronunciation guidance, CEFR level, and lexical relations still require independent source-by-source verification.
- In particular, examples/glosses were corrected where the original was misleading or unnatural (e.g. `abortive`, `admonish`, `anathema`, `anthropologist`, `barometer`, and `begrudge`).
- Automated checks are structural and cannot certify semantic accuracy, naturalness, IPA accuracy, or CEFR placement.
- The validation script was updated to support both legacy top-level JSON arrays and the newer `{"words": [...]}` format. A prior CI failure was caused by the validator assuming every asset used the newer wrapper format.


## Automated verification results
- On commit `ce76abf7e2dfa8a862c4f8a0e95e2b7c747662a4`, the vocabulary-asset validator passed and the Gradle `:app:compileDebugKotlin` plus `:app:testDebugUnitTest` step completed successfully.
- Debug APK assembly and artifact upload also completed successfully on commit `b54f93f97594aafc68f97c99e63355255adb7f07`, which contained the same 816-record vocabulary asset and the three editorial corrections.
- Workflow run details: [Vocabulary checks](https://github.com/iman2pyman/AmericanLifeEnglish/actions/runs/46702292783) · [Debug APK build](https://github.com/iman2pyman/AmericanLifeEnglish/actions/runs/46702009534).
