# Vocab app: starter core

## Stack
Kotlin + Jetpack Compose (mobile) + Compose for TV (preferred over legacy Leanback). Shared pure-Kotlin logic, Room as source of truth, Supabase for auth/sync.

## Layout
    core/    models, SM-2, OCR row parser, service interfaces + mocks  (included)
    data/    Room, sync outbox, API clients                            (to build)
    mobile/  phone/tablet UI                                           (staging screen only)
    tv/      10-foot UI                                                (flashcard screen only)

## Navigation
- Mobile: bottom bar Home / Library / Scan / Profile. Flow: Scan -> Staging -> Deck Editor. Deck -> Flashcards, Learn, Test, Match.
- TV: side drawer Home / Decks / Couch Quiz. D-pad only: OK flips, Left = again, Right = good, Back exits.

## Sync and safety
- Write to Room first, queue in an outbox, push when online. Last write wins on `updatedAt`; deletes are tombstones. ReviewLog is append-only.
- LLM and image keys stay on your server. Enforce quotas there; the client limiter is only a courtesy.
- Arabic OCR: ML Kit text recognition does not read Arabic. Use Tesseract or a cloud OCR for it.
- Crop/dewarp: ML Kit Document Scanner.

## Test
    gradle :core:test
