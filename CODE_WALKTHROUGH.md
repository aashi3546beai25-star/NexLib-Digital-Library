# NexLib Code Walkthrough

Read this beside the Java files. Each source file has short comments too. The package folders follow the organization shown in your VS Code screenshot.

## `src/app/NexLibApp.java` - the main flow

- `main` is where Java begins. It creates `InputReader`, then creates `LibraryService` using `books.txt`.
- The first `try/catch` handles a file read error on startup. If the file cannot be read, the app prints an explanation and returns.
- `running` controls the `while` loop. The menu repeats while `running` is true.
- `switch (choice)` checks the typed menu choice. Each `case` calls one short action method; `break` finishes that case.
- Option `0` saves the books and sets `running` false so the loop ends.
- The catch blocks print expected validation, ID, status, or file errors without crashing the menu.
- `add`, `display`, `search`, `borrow`, `giveBack`, `remove`, and `report` each do one menu action.

## Packages and files

- `app/Menu.java` prints the menu options. `app/InputReader.java` reads a complete line from the keyboard with `Scanner`.
- `model/Book.java` represents one book with private fields, getter methods, borrowing rules, and conversion to/from a saved text row.
- `model/BookStatus.java` is an enum. A status can only be `AVAILABLE` or `BORROWED`.
- `util/BookValidator.java` rejects blank text and the `|` character reserved by the save format.
- `service/Library.java` stores books in an `ArrayList` for listing and a `HashMap` for ID lookup. `add` rejects duplicate IDs; `remove` checks the ID and refuses to remove a borrowed book.
- `util/BookSearch.java` looks up the typed ID in the map and ignores letter case.
- `service/LibraryService.java` connects book actions to storage. After a change it saves the updated collection.
- `storage/BookStorage.java` reads and writes `books.txt` with buffered character streams. Try-with-resources closes the file automatically. It skips damaged rows.
- `util/BookSorter.java` copies and sorts books by title using `Comparator` and the `Book::getTitle` method reference.
- `util/BookReport.java` uses a Stream, `filter`, a lambda (`book -> ...`), and `count` to count books with a status.
- `exception/` contains three small exception classes for duplicate IDs, missing IDs, and borrowing an already borrowed book. The menu catches and displays their messages.
- `test/package-info.java` marks the test package shown in the project layout. No test framework is needed to run the app.

## Short viva speech

> NexLib is a basic terminal library management application. Book represents one book and BookStatus represents whether it is available or borrowed. Library stores books in an ArrayList and a HashMap. LibraryService connects the menu actions to BookStorage, which saves records in books.txt. The app can add, display, search, borrow, return, and remove books. BookSorter uses Comparator, and BookReport uses Stream filter and count. Typing a book ID simulates an RFID scan. This simple version uses a text file and does not connect to RFID hardware or JDBC.

## Quick demonstration

1. Run the app. Choose `1`; enter `B101`, `Java Basics`, `A. Writer`.
2. Choose `2` and point out the record.
3. Choose `4`; enter `B101`. Choose `7` to show the counts.
4. Choose `5`; enter `B101`. Choose `0` to save and exit.
5. Run again and choose `2` to show the saved record was loaded.
