package app;

import java.sql.SQLException;
import service.LibraryService;

// Reads the book details and asks the service to add the book.
public class AddBookAction {
    public void run(InputReader input, LibraryService service) throws SQLException {
        String id = input.read("Book ID: ");
        String title = input.read("Title: ");
        String author = input.read("Author: ");
        service.addBook(id, title, author);
        System.out.println("Book added.");
    }
}
