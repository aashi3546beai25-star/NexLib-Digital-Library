package app;

import java.sql.SQLException;
import service.LibraryService;

// Removes an available book from the catalog.
public class RemoveBookAction {
    public void run(InputReader input, LibraryService service) throws SQLException {
        service.removeBook(input.read("Book ID to remove: "));
        System.out.println("Book removed.");
    }
}
