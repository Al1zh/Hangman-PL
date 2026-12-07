# Markdown-to-HTML Converter (Java)

A modular, dependency-free Java application that parses plain-text Markdown (`.md`) files and converts them into clean, valid HTML5 (`.html`) documents.

## Links
- **Presentation (Google Slides):** [Open Presentation](https://drive.google.com/file/d/1wO4KTWKUiX_Pj4PKaIDy2G_IIMSXctTA/view?usp=sharing)
- **Video Walkthrough (20-min Demo):** [Watch Video](https://docs.google.com/videos/d/1CqtVPncW3n-roKeNpLF1L1ACiZvjvAWoLZ6R4Ifwukg/play?usp=sharing)

## Overview
### Design & Architecture
The converter follows a two-stage pipeline:
1. **Block-Level State Machine (`convertMarkdownToHtml`):** Processes the input line by line while tracking active states (`inCodeBlock`, `inUnorderedList`, `inOrderedList`, and `paragraphBuffer`) to group multi-line blocks cleanly.
2. **Single-Pass Inline Scanner (`parseInline`):** Scans each line character by character to resolve `` `code` ``, `**bold**`, `*italic*`, and `[anchor](url)` links while escaping raw HTML characters (`&`, `<`, `>`).

### Challenges & Solutions
- **Unmatched Markers:** A naive regex replacement can produce broken HTML tags when a user leaves an unclosed `**` or `[link](url`. Using an index-based scanner with closing-delimiter checks ensures unmatched markers safely remain literal text.
- **Formatting Inside Code:** Markdown syntax inside `` `inline code` `` or ```` ```fenced blocks``` ```` must not be parsed. The parser disables inline formatting inside backticks and escapes `<`, `>`, and `&` first.
- **Multi-line Paragraphs:** Plain text lines separated by single newlines are buffered and joined into a single `<p>...</p>` block until a blank line or another block element appears.

### Possible Improvements
- Support nested lists (indented sub-lists) and tables (`| col |`).
- Support Markdown images (`![alt](src)`) and strikethrough (`~~text~~`).
- Add custom CSS theme injection in the generated HTML `<head>`.

## Algorithms & Data Structures
- **Line-by-Line State Tracking:** `O(N)` time complexity over total characters, using boolean state flags and `StringBuilder` buffers to avoid costly string concatenation.
- **Character-by-Character Inline Scanner:** `O(M)` per line (with bounded lookahead via `indexOf`), supporting nested emphasis (`**bold with *italic* inside**`) via recursive calls.
- **Data Structures:** `List<String>` for storing file lines, `StringBuilder` for efficient HTML construction, and `BufferedReader` / `BufferedWriter` for UTF-8 file I/O.

## Project Structure
```
MarkdownToHtmlProject/
├── src/
│   └── MarkdownToHtmlConverter.java     # Main source code (14 modular functions)
├── tests/
│   ├── input_1.md ... input_12.md       # 12 test input files (normal & edge cases)
│   └── output_1.html ... output_12.html # 12 expected HTML output files
├── screenshots/
│   ├── tests_passed.png                 # Console test results (12/12 passed)
│   └── browser_result.png               # Rendered HTML output in browser
└── README.md
```[
]()
## How to Run
```bash
# Compile
javac src/MarkdownToHtmlConverter.java

# Run interactive menu / automated test suite (12 tests)
java -cp src MarkdownToHtmlConverter

# Or convert a specific file via CLI arguments
java -cp src MarkdownToHtmlConverter tests/input_1.md tests/actual_1.html
```

## Test Cases Summary
| Test | Focus Area |
| :--- | :--- |
| `input_1.md` | Assignment sample (headings, bold, italic, code, links, list, blockquote) |
| `input_2.md` | Headings H1–H6 and invalid H7 (`#######`) edge case |
| `input_3.md` | Multi-line paragraphs separated by blank lines |
| `input_4.md` | Unordered (`-`, `*`) and ordered (`1.`, `2.`) lists |
| `input_5.md` | Fenced code blocks (` ``` `) with `<`, `>`, `&` and disabled Markdown |
| `input_6.md` | Horizontal rules (`---`, `-----`) |
| `input_7.md` | Blockquotes (`>`) with inline bold and links |
| `input_8.md` | Combined & nested inline formatting |
| `input_9.md` | Edge case: unclosed `**`, `*`, `` ` ``, and broken `[link](...` |
| `input_10.md` | Edge case: raw HTML & XSS character escaping (`<script>`, `&`, `<`, `>`) |
| `input_11.md` | Edge case: completely empty `.md` file |
| `input_12.md` | Full integration test combining all block & inline features |

## Screenshots
<img src="screenshots/tests_passed.png" alt="Tests Passed">

<img src="screenshots/browser_result.png" alt="Browser Output">
