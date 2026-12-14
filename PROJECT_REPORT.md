# NexLib: Basic Library Management System

## 1. Introduction

NexLib is a menu-driven Java console application for keeping a small library catalog. A user can add, view, search, borrow, return, and remove books. Book records are stored in a MySQL database using JDBC. The catalog can also be exported to or imported from a simple CSV file.

The project is designed for a beginner code walkthrough. Each menu action has its own short class, and the program uses standard Java topics from the Programming in Java course.

## 2. Objectives

- Apply classes, objects, constructors, encapsulation, and enums.
- Use `ArrayList` and `HashMap` to keep and find books.
- Validate input and handle common errors with exceptions.
- Connect Java to MySQL using JDBC.
- Use `PreparedStatement` for database changes and `ResultSet` to read books.
- Demonstrate sorting, a lambda, the Stream API, and a basic thread.
- Read and write a simple CSV catalog with buffered character streams.

## 3. Project Features

1. Add a book with a unique ID, title, and author.
2. Display books sorted by title or author.
3. Search for a book by ID.
4. Borrow and return a book.
5. Remove an available book.
6. Show total, available, and borrowed counts.
7. Export books to `books.csv` and import books from that file.
8. Keep the catalog in MySQL between program runs.

## 4. How the Program Is Organized

The `src` folder contains 34 Java files.

| Package | Purpose |
| --- | --- |
| `app` | Main loop, menu, input, and one class per menu action |
| `database` | JDBC connection settings, table setup, and book queries |
| `exception` | Named errors for duplicate IDs, missing books, and borrowed books |
| `model` | `Book` and `BookStatus` |
| `service` | Library rules and coordination between collections and JDBC |
| `storage` | CSV import and export |
| `util` | Validation, ID search, sorting, report counts, and audit task |

## 5. Main Program Flow

`NexLibApp.main` creates the MySQL database and table if needed, loads existing books through `BookDatabase`, and then shows the menu in a loop. `MenuController` sends the selected number to an action class. The action calls `LibraryService`, which checks the requested operation and updates both the in-memory `Library` and MySQL.

`Library` uses an `ArrayList<Book>` for listing and a `HashMap<String, Book>` for ID searches. `Book` keeps its fields private and changes its status through `borrow` and `giveBack` methods.

## 6. Database Design

The program creates one table called `books` inside the `nexlib` database:

| Column | Type | Purpose |
| --- | --- | --- |
| `id` | `VARCHAR(30)` | Unique book ID and primary key |
| `title` | `VARCHAR(200)` | Book title |
| `author` | `VARCHAR(150)` | Author name |
| `status` | `VARCHAR(20)` | `AVAILABLE` or `BORROWED` |

`BookDatabase.findAll` reads rows with `SELECT` and `ResultSet`. `insert`, `update`, and `delete` use `PreparedStatement` parameters. `DatabaseConnection` opens connections using the JDBC `DriverManager`.

## 7. Syllabus Mapping

- **OOP and encapsulation:** `Book`, `Library`, services, and action classes.
- **Strings and validation:** `BookValidator` checks empty text and commas used by the simple CSV format.
- **Exceptions:** duplicate IDs, missing IDs, already-borrowed books, and database or file errors.
- **Collections:** `ArrayList`, `HashMap`, `List<Book>`, and `Map<String, Book>`.
- **Sorting:** `Comparator<Book>` implementations for title and author.
- **JDBC:** connection setup, table creation, `SELECT`, `INSERT`, `UPDATE`, `DELETE`, `PreparedStatement`, and `ResultSet`.
- **Lambda and Stream API:** `BookReport` filters books by status and counts the results.
- **Threads:** `CatalogAuditTask` extends `Thread`; `ReportAction` starts it and waits with `join`.
- **Generics:** used in collection types such as `List<Book>` and `Map<String, Book>`.
- **File handling:** `BookCsvExporter` and `BookCsvImporter` use buffered readers and writers with try-with-resources.

## 8. Setup and Run

Install JDK 21, MySQL Server, and MySQL Connector/J. Put the connector jar at `lib/mysql-connector-j.jar`, put your MySQL password in the ignored local `mysql-password.txt` file, start MySQL, and run `run.bat`. The program creates the database and table on its first run.

## 9. Current Scope

This is a beginner catalog project. It does not implement student accounts, login roles, reservations, fines, RFID hardware, or automated overdue tracking. CSV import/export is a simple three-column format (`id,title,author`); commas are not allowed inside fields so the parsing remains easy to explain.
