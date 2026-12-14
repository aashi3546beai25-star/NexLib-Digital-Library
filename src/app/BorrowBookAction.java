package app;

import java.sql.SQLException;
import service.LibraryService;

// Borrows the book with the ID entered by the user.
public class BorrowBookAction {
    public void run(InputReader input, LibraryService service) throws SQLException {
        service.borrowBook(input.read("Book ID to borrow: "));
        System.out.println("Book borrowed.");
    }
}
