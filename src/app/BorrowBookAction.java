package app;

import java.sql.SQLException;
import service.LibraryService;

// Borrows the book with the ID entered by the user.
public class BorrowBookAction {
    public void run(InputReader input, LibraryService service) throws SQLException {
        String bookId = input.read("Book ID to borrow: ");
        String studentId = input.read("Student ID: ");
        service.borrowBook(bookId, studentId);
        System.out.println("Book borrowed.");
    }
}
