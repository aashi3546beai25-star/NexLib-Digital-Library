# NexLib: Viva and Code Walkthrough Guide

## Short introduction

> NexLib is a basic Java library catalog system. I can add, display, search, borrow, return, and remove books. The book data is stored in MySQL using JDBC. I also use collections to manage the catalog, a Stream to count book statuses, a simple thread for the report, and CSV files for import and export. The project is split into small classes so each part has one clear job.

## Explain one book operation

Use **Add a book** as the example:

1. `Menu.show` prints the menu.
2. `NexLibApp` reads the menu number with `InputReader`.
3. `MenuController` selects `AddBookAction`.
4. `AddBookAction` reads the ID, title, and author.
5. `LibraryService.addBook` creates a `Book` and asks `Library` to check the ID.
6. `BookDatabase.insert` sends an `INSERT` query to MySQL with a `PreparedStatement`.

## Common viva questions

### Why use a `Book` class?

It keeps the information and behavior for one book together. Its fields are private, and its methods control borrowing and returning.

### Why use both `ArrayList` and `HashMap`?

The list is convenient for displaying all books. The map finds one book quickly using its ID.

### What is JDBC?

JDBC is Java's API for connecting to a database. NexLib gets a connection through `DriverManager`, sends SQL, and reads results from a `ResultSet`.

### Why use `PreparedStatement`?

It lets the program put values into query placeholders such as `?`. This keeps the SQL easier to read and avoids joining user input into the query string.

### What does the question mark in SQL mean?

It is an empty spot for a value. `setString` puts the book's ID, title, or author into that spot before the query runs.

### What does the `BookDatabase` class do?

It contains the database operations for reading, adding, updating, and deleting books.

### Where is the Stream API used?

`BookReport.count` uses `stream`, `filter`, a lambda condition, and `count` to count books with one status.

### Where is multithreading used?

`CatalogAuditTask` extends `Thread`. `ReportAction` starts it and uses `join` to wait until the counts are ready.

### Why can book fields not contain commas?

The beginner CSV reader splits each row at commas. Disallowing commas in fields keeps the import/export code short and easy to explain.

### What does `join` do in the report?

It makes the main program wait for the report thread to finish counting before printing its results.

### What does try-with-resources do?

It closes the database connection, reader, or writer automatically when the `try` block ends.

### Where are exceptions handled?

Book rules throw named exceptions such as `DuplicateBookException` and `BookNotFoundException`. `NexLibApp` catches them and prints a message so the menu can continue.

## Demonstration sequence

1. Start MySQL and run `run.bat`.
2. Add a book with ID `B101`, title `Java Basics`, and author `A. Writer`.
3. Display and search for `B101`.
4. Borrow the book, show the report, and return it.
5. Export to `books.csv` and point out the three columns.
6. Restart the program and show that the record remains in MySQL.

## Topics not implemented

The program does not have student accounts, reservations, overdue fines, RFID hardware, or advanced thread coordination. The report and walkthrough describe only the code that is present.
