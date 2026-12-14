# NexLib Code Walkthrough

NexLib is a small library program. The menu calls one action class, the service applies the library rules, and `BookDatabase` uses JDBC to read or change MySQL.

## Main flow

- `app/NexLibApp.java` is where Java starts. It creates the database and table if needed, loads the books, and repeats the menu until the user exits.
- `app/Menu.java` prints the numbered choices.
- `app/InputReader.java` reads a full line from the keyboard.
- `app/MenuController.java` matches a menu number to its action class.
- `app/AddBookAction.java`, `DisplayBooksAction.java`, `SearchBookAction.java`, `BorrowBookAction.java`, `ReturnBookAction.java`, `RemoveBookAction.java`, and `ReportAction.java` each perform one menu task.

## Book and library rules

- `model/Book.java` stores one book's ID, title, author, and status.
- `model/BookStatus.java` limits status to `AVAILABLE` or `BORROWED`.
- `service/Library.java` keeps books in an `ArrayList` and a `HashMap` for ID lookup. It checks for duplicate IDs and prevents borrowed books from being removed.
- `service/LibraryService.java` applies book actions and asks the database class to save changes.
- `exception/` contains small named errors for duplicate IDs, missing books, and borrowing an already borrowed book.
- `util/BookValidator.java` checks the text entered for a book.
- `util/BookSearch.java` looks up an ID in the map.
- `util/BookSorter.java`, `BookTitleComparator.java`, and `BookAuthorComparator.java` sort copies of the catalog.

## MySQL and JDBC

- `database/DatabaseConfig.java` holds the MySQL username and password for your local server.
- `database/DatabaseConnection.java` opens JDBC connections.
- `database/DatabaseSetup.java` creates the `nexlib` database and `books` table when needed.
- `database/BookDatabase.java` runs the basic SQL operations. `findAll` uses `SELECT` and `ResultSet`; `insert`, `update`, and `delete` use `PreparedStatement` parameters.
- MySQL Connector/J is required when running the program. The setup steps are in `README.md`.

## CSV file handling

- `storage/BookCsvExporter.java` writes the catalog to `books.csv` with a `BufferedWriter`.
- `storage/BookCsvImporter.java` reads `books.csv` with a `BufferedReader` and creates available books from its rows.
- The simple CSV format has three columns: `id,title,author`. To keep parsing easy to explain, book fields cannot contain commas.
- `app/ExportBooksAction.java` and `ImportBooksAction.java` connect import/export to menu choices 8 and 9. Imported books are saved to MySQL.

## Collections, Stream API, and threading

- `util/BookReport.java` uses `stream`, `filter`, a lambda, and `count` to count books by status.
- `util/CatalogAuditTask.java` extends Java's `Thread` class and runs that count in a separate thread.
- `app/ReportAction.java` starts the thread and waits for its result using `join`.
- `run.bat` gathers the Java files, compiles them, and starts `NexLibApp`.

## Short viva speech

> NexLib is a basic Java library catalog program. The Book class stores each book, and Library checks IDs and tracks books with an ArrayList and HashMap. MenuController sends each choice to a small action class. LibraryService applies the rules, while BookDatabase uses JDBC to save and load the records in MySQL. The report demonstrates a lambda, the Stream API, and a simple thread. The project is split into small files so each part is easy to explain.
