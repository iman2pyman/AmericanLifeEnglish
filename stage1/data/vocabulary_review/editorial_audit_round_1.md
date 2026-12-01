# Vocabulary import — editorial audit round 1

Date: 2026-12-01  
Branch: main  
Asset: stage1/app/src/main/assets/vocabulary_additional_025.json

## Structural audit
- 816 imported records and 816 unique headwords within this asset.
- All 10 required fields are populated.
- CEFR labels: 813 C1 and 3 B2.
- IPA fields have opening and closing slash delimiters.
- The app's existing asset loader discovers vocabulary_additional_###.json files automatically.

## Editorial corrections applied
- abjure: clarified “formally renounce/reject”; it does not mean merely “break an oath”.
- abstemious: specified restraint in eating and drinking rather than the broad sense “pious”.
- accost: clarified approaching and addressing someone, often unexpectedly or boldly.
- artless: corrected the Persian gloss and translated “won him over” idiomatically.
- urbane: replaced unnatural Persian phrasing with “باوقار، مؤدب و خوش‌برخورد”.

## Held out for editorial decision
These five records remain outside the production asset in the candidate review file:
- cliché, façade, passé: valid English forms, but need an accent-insensitive duplicate check against the complete existing vocabulary.
- laborinth: likely misspelling of labyrinth.
- plaintif: misspelling; standard spelling is plaintiff.

## Limitation
This is a structural audit plus a targeted editorial pass, not a complete expert verification of all 816 definitions, IPA transcriptions, CEFR levels, collocations, and example translations. All imported entries therefore remain marked imported_pending_editorial_review and ready_flag=false. No record has been promoted to approved/release-ready solely on the basis of automated checks.

## Continuous integration
A Python validator checks JSON validity, required fields, unique headwords, allowed CEFR labels, and IPA slash delimiters. The learning-check workflow runs on relevant pushes and pull requests. The debug APK workflow is configured to run when an additional vocabulary asset changes, ensuring vocabulary assets are packaged into the tested APK.
