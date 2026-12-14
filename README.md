# NexLib - Basic Java Library Project

A basic terminal library program for adding, viewing, finding, borrowing, returning, and removing books. It saves records in `books.txt` and shows an availability count.

The screenshot's RFID idea is simulated by typing a book ID (for example `B101`). No RFID device, database, or extra Java library is needed.

## Open in VS Code

1. Install JDK 21 (recommended by the course) and the **Extension Pack for Java**.
2. In VS Code choose **File > Open Folder...** and open the `NexLib` folder.
3. Open **Terminal > New Terminal** and run:

   ```powershell
   javac -d out @src/sources.txt
   java -cp out app.NexLibApp
   ```

   Or double-click `run.bat` on Windows. In VS Code, press **Ctrl+Shift+B** to run the included task.

4. Choose a menu number. Add a sample book (`B101`, `Java Basics`, `A. Writer`), borrow it, return it, and choose `0` to save and exit.

`books.txt` is created beside the `src` folder after saving. Leave it there to keep the records.

## Source layout

The folders follow the format in your screenshot. The project has 15 main Java classes plus a small `package-info.java` in `test`.

- `src/app` - main program, menu, and keyboard input
- `src/exception` - clear error types
- `src/model` - Book and BookStatus
- `src/service` - library collections and book actions
- `src/storage` - load and save the text file
- `src/test` - reserved test package
- `src/util` - validation, search, sorting, and report helpers

## Syllabus ideas shown

Classes, objects, constructors, encapsulation, ArrayList, HashMap, generics, enum, Comparator, lambda expression, Stream API, file handling, validation, and exception handling.

This simple version does not include a database/JDBC, real RFID hardware, or multithreading; those add setup and are not needed for this terminal demo.

See `CODE_WALKTHROUGH.md` for what to explain during a line-by-line presentation.
