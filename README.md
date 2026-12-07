# Console Hangman Game (Java)

A clean, dependency-free Java console application implementing the classic word-guessing game **Hangman** (`Hangman.java`). Built strictly on standard `java.util.*` utilities, featuring ASCII gallows visualization, state tracking, and multi-layer input validation.

## Links
- **Presentation (Google Slides):** [Open Presentation](#) *(https://drive.google.com/file/d/1wO4KTWKUiX_Pj4PKaIDy2G_IIMSXctTA/view?usp=sharing)*
- **Video Walkthrough:** [Watch Video](#) *(https://docs.google.com/videos/d/1CqtVPncW3n-roKeNpLF1L1ACiZvjvAWoLZ6R4Ifwukg/play?usp=sharing)*

## Overview
### Design & Architecture
The application is contained in a single `Hangman` class with two methods (`main` and `hasHiddenLetters`) and follows a clear execution flow:
1. **Immutable Configuration (`WORDS` & `HANGMAN_PICS`):** Stores the dictionary of 7 IT-related Russian words and 7 ASCII art stages representing the gallows from 0 to 6 mistakes.
2. **State Initialization:** Uses `Random` to pick a secret word, initializes a `char[]` mask filled with underscores (`_`), sets up a `HashSet<Character>` for guessed letters, and syncs `maxMistakes` with `HANGMAN_PICS.length - 1`.
3. **Interactive Game Loop (`while`):** Continues while `mistakes < maxMistakes` and unrevealed letters remain. Each turn renders the current gallows stage, masked word, used letters, and remaining attempts.
4. **Input Validation & Turn Resolution:** Filters out empty strings, multi-character inputs, non-letters, and duplicate guesses before revealing matching characters or incrementing the mistake counter.

### Challenges & Solutions
- **Invalid & Messy User Input:** Users may enter spaces, lowercase letters, numbers, or multiple characters at once. Calling `trim()`, normalizing via `toUpperCase(Locale.ROOT)`, and checking `input.length() != 1 || !Character.isLetter(input.charAt(0))` prevents crashes and invalid state updates.
- **Duplicate Guesses:** Penalizing a player twice for the same wrong letter would break game balance. Storing all valid attempts in a `HashSet<Character>` (`usedLetters`) catches repeats immediately and skips the turn without penalty.
- **Keeping Visuals and Attempts Synced:** Hardcoding attempt limits can cause `ArrayIndexOutOfBoundsException` if ASCII frames change. Deriving `maxMistakes = HANGMAN_PICS.length - 1` guarantees the mistake counter always matches the available frames.

### Possible Improvements
- Load the word dictionary dynamically from an external `.txt` or `.json` file.
- Add difficulty levels (e.g., short, medium, and long words).
- Wrap the game loop in a replay prompt (`Play again? Y/N`) and track win/loss statistics across rounds.

## Algorithms & Data Structures
- **Duplicate Lookup (`HashSet<Character>`):** `O(1)` average time complexity for checking `usedLetters.contains(letter)` and inserting new guesses.
- **Word Mask & Reveal (`char[]`):** `O(L)` linear scan (where `L` is the secret word length) both in `hasHiddenLetters` and when revealing all occurrences of a matched letter.
- **Random Selection (`Random`):** `O(1)` uniform index selection via `random.nextInt(WORDS.length)`.

## Project Structure
```
HangmanProject/
├── src/
│   └── Hangman.java                 # Main source code (WORDS, HANGMAN_PICS, game loop)
├── screenshots/
│   ├── gameplay.png                 # Console gameplay & ASCII stages
│   └── win_loss.png                 # Win/loss screen & input validation examples
└── README.md
```

## How to Run
```bash
# Compile (with UTF-8 encoding for Cyrillic support)
javac -encoding UTF-8 src/Hangman.java

# Run the game
java -cp src Hangman
```

## Input Validation & Edge Cases
| Scenario | Input Example | Program Behavior |
| :--- | :--- | :--- |
| **Empty / Whitespace Input** | `""` or `"   "` | Prints `"Ввод не может быть пустым!"` and re-prompts without penalty |
| **Multiple Characters** | `"АБВ"` or `"слово"` | Prints `"Пожалуйста, введите одну букву!"` and re-prompts |
| **Non-Letter Character** | `"5"`, `"?"`, `"_"` | Rejected by `Character.isLetter()`, prompts for a single letter |
| **Lowercase Letter** | `"а"` | Normalized to `'А'` via `toUpperCase(Locale.ROOT)` and processed normally |
| **Repeated Letter** | `'А'` (entered twice) | Prints `"Вы уже вводили эту букву!"` without deducting attempts |
| **EOF / Stream Closed** | `Ctrl+D` / `Ctrl+Z` | Safely exits loop via `if (!scanner.hasNextLine()) break;` and closes `Scanner` |

## Screenshots
<img src="screenshots/gameplay.png" alt="Gameplay Output">

<img src="screenshots/win_loss.png" alt="Win and Loss Output">
