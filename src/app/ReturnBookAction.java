package app;

import java.sql.SQLException;
import service.LibraryService;

// Returns the book with the ID entered by the user.
public class ReturnBookAction {
    public void run(InputReader input, LibraryService service) throws SQLException {
        service.returnBook(input.read("Book ID to return: "));
        System.out.println("Book returned.");
    }
}
