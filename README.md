# NexLib - Basic Java Library Project

NexLib is a menu-driven Java program for adding, viewing, searching, borrowing, returning, and removing books. It stores books, students, and active loans in MySQL through JDBC.

## What you need

- JDK 21
- MySQL Server running on this computer
- MySQL Connector/J saved as `lib/mysql-connector-j.jar`

The program creates the `nexlib` database and its tables the first time it starts. It also adds three starter books and three starter students if those tables are empty. The default MySQL username is `root`. Put your MySQL password on one line in `mysql-password.txt` in the project folder. Git ignores this local password file, so it is not pushed to GitHub.

## Run in VS Code

1. Open this folder in VS Code.
2. Put the MySQL Connector/J jar in `lib` and name it `mysql-connector-j.jar`.
3. Make sure the MySQL service is running.
4. Run `run.bat` from File Explorer, or in the VS Code terminal:

   ```powershell
   .\run.bat
   ```

5. Use option `2` to see the starter books and option `10` to see student IDs (`STU101`, `STU102`, `STU103`). Borrow a book by entering its book ID and one of those student IDs.

## Source layout

The `src` folder contains 37 Java files. Each menu action has its own small class so it is easier to follow during a code walkthrough.

- `src/app` - program start, menu, input, and one class for each menu action
- `src/database` - MySQL connection, initial table setup, and JDBC book queries
- `src/exception` - errors shown for duplicate and missing book IDs
- `src/model` - books, students, and book status
- `src/service` - library rules and coordination between the menu and database
- `src/storage` - CSV catalog import and export
- `src/util` - input checks, searching, sorting, and reports

## Syllabus topics shown

- Classes, objects, constructors, encapsulation, and enums
- `ArrayList`, `HashMap`, and generic collection types
- Exceptions and input validation, including unknown student IDs
- JDBC connections, `Statement`, `PreparedStatement`, and `ResultSet`
- Lambda expression and Stream API in the availability report
- `Comparator` for sorting by title or author
- A basic background thread for the library report
- MySQL data persistence
- Buffered file reading and writing for catalog CSV import/export

This is a small learning project. It has no login system, RFID hardware, reservation queue, or fine calculation.
