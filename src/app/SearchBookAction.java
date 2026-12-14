package app;

import java.sql.SQLException;
import service.LibraryService;

// Finds and prints a book using its ID.
public class SearchBookAction {
    public void run(InputReader input, LibraryService service) throws SQLException {
        System.out.println(service.findBook(input.read("Book ID: ")));
    }
}
