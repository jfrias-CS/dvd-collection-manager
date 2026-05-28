# DVD Collection Manager

> Java OOP application demonstrating clean separation of domain model from user interface — the same `DVDCollection` model is exposed through both a Swing GUI **and** a console UI, validated with a JUnit test suite.

[![Java](https://img.shields.io/badge/built%20with-Java-007396.svg)](https://www.java.com/)
[![Swing](https://img.shields.io/badge/UI-Swing-5382A1.svg)](https://docs.oracle.com/javase/tutorial/uiswing/)
[![JUnit](https://img.shields.io/badge/tests-JUnit-25A162.svg)](https://junit.org/)

Built for CS 401 Software Engineering at CSU East Bay. ~2,000 lines of Java across domain, two UI implementations, and a test suite.

---

## What it does

A movie collection manager that lets users:

- Load a DVD catalog from a text file (`title,rating,runtime`)
- Add, modify, or remove DVDs
- View the list with cover-art rendering in the GUI
- Persist edits back to disk
- Run the same workflow via either the **graphical UI** (Swing) or the **console UI** (text menu)

The same `DVDCollection` domain class backs both UIs, demonstrating the **separation of concerns** principle — UI layer talks to the model only through the `DVDUserInterface` interface.

---

## Architecture

### Class diagram

```mermaid
classDiagram
    class DVD {
        -String title
        -String rating
        -int runningTime
        +DVD(title, rating, runningTime)
        +getTitle() String
        +getRating() String
        +getRunningTime() int
        +setTitle(String)
        +setRating(String)
        +setRunningTime(int)
        +toString() String
    }

    class DVDCollection {
        -ArrayList~DVD~ dvds
        -String filename
        +add(DVD)
        +remove(int)
        +modify(int, DVD)
        +load(String filename)
        +save(String filename)
        +getDVDs() ArrayList~DVD~
        +size() int
    }

    class DVDUserInterface {
        <<interface>>
        +processCommands()
        +getFile()
        +displayDVDs()
    }

    class DVDConsoleUI {
        -DVDCollection dvdlist
        +processCommands()
        +getFile()
        +displayDVDs()
    }

    class DVDGUI {
        -DVDCollection dvdlist
        -JFrame mainPanel
        -ImageIcon defaultImageIcon
        -JList~String~ dvdJList
        +processCommands()
        +getFile()
        +displayDVDs()
        -updateImagePanel()
    }

    class DVDManager {
        +main(String[] args)
    }

    DVDUserInterface <|.. DVDConsoleUI : implements
    DVDUserInterface <|.. DVDGUI : implements
    DVDCollection o-- "0..*" DVD : contains
    DVDConsoleUI --> DVDCollection : uses
    DVDGUI --> DVDCollection : uses
    DVDManager ..> DVDConsoleUI : creates
    DVDManager ..> DVDGUI : creates
```

### Sequence — Load → Display → Edit → Save

```mermaid
sequenceDiagram
    actor User
    participant UI as DVDUserInterface<br/>(GUI or Console)
    participant Coll as DVDCollection
    participant FS as FileSystem
    participant Domain as DVD

    User->>UI: Start app
    UI->>UI: getFile()
    User-->>UI: filename
    UI->>Coll: load(filename)
    Coll->>FS: read lines
    FS-->>Coll: "TITLE,RATING,RUNTIME"
    loop For each line
        Coll->>Domain: new DVD(title, rating, runtime)
        Domain->>Domain: validate fields
        Domain-->>Coll: DVD instance
        Note over Coll: add to ArrayList
    end
    Coll-->>UI: load complete
    UI->>UI: displayDVDs()
    UI-->>User: shows collection

    User->>UI: Add / Modify / Remove
    UI->>Coll: mutate collection
    Coll-->>UI: updated state
    UI-->>User: refreshed view

    User->>UI: Save
    UI->>Coll: save(filename)
    loop For each DVD
        Coll->>Domain: toString()
        Domain-->>Coll: "TITLE,RATING,RUNTIME"
    end
    Coll->>FS: write lines
    FS-->>Coll: success
    Coll-->>UI: saved
    UI-->>User: confirm
```

### File responsibilities

| File | Responsibility |
| --- | --- |
| `DVD.java` | Domain object (title, rating, runtime) with validation |
| `DVDCollection.java` | Collection wrapper with CRUD + I/O |
| `DVDUserInterface.java` | Contract both UI implementations honor |
| `DVDGUI.java` | Swing UI with custom dark theme (~850 LOC) |
| `DVDConsoleUI.java` | Text-menu UI for the same operations |
| `DVDManager.java` | Entry point; selects UI implementation |
| `DVDCollectionTester.java` | Driver/tester for the collection |
| `testing/*.java` | JUnit suite + test runner |

---

## Tech stack

| Layer | Tool |
| --- | --- |
| Language | Java (target JVM 11+) |
| GUI | Swing (`javax.swing.*`) with custom color palette |
| Testing | JUnit + `TestRunner` suite runner |
| Build | Eclipse project (compatible with `javac` direct build) |

---

## Build & run

### Compile

```bash
# From the repo root
javac -d bin $(find dvdapp testing -name "*.java")
```

### Run the GUI

```bash
java -cp bin dvdapp.DVDManager
```

Select the GUI option when prompted. Use `dvd.txt` as the input file (sample data included).

### Run the test suite

```bash
java -cp bin testing.TestRunner
```

---

## Image assets

The GUI loads a default movie icon from `images/MOVIE_ICON.png` and per-movie cover art from `images/{TITLE}.png` (uppercase, spaces → underscores).

**A placeholder SVG is provided** at `images/MOVIE_ICON.svg`. To render it to the expected PNG format:

```bash
# Using librsvg (install with: brew install librsvg)
rsvg-convert -h 256 images/MOVIE_ICON.svg > images/MOVIE_ICON.png
```

Or supply your own cover art at the expected paths. **Per-movie cover images are not included** — original DVD cover art is studio-copyrighted and shouldn't be redistributed in a public repo.

---

## Sample data

Three text files are included for testing:

- `dvd.txt` — main catalog (15 movies)
- `dvddata.txt` — small alternate catalog (3 movies)
- `file1.txt` — minimal catalog (5 movies including test entries)

Format: `TITLE,RATING,RUNTIME_MINUTES` per line. Ratings: `G`, `PG`, `PG-13`, or `R` (validated at load).

---

## What I'd change in v2

- Replace the `(title, rating, runtime)` text file with structured JSON or a small embedded DB.
- Externalize the Swing color palette (currently hardcoded in `DVDGUI`).
- Replace `DVDCollectionTester` with proper JUnit 5 parameterized tests covering edge cases.
- Add a Maven or Gradle build to remove the Eclipse dependency.
- Consider JavaFX as a more modern alternative to Swing for future iterations.

---

## License

MIT (or pick whichever you prefer — see [`choosealicense.com`](https://choosealicense.com)).
