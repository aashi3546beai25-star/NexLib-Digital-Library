package exception;

// A clear error when someone tries to borrow a borrowed book.
public class BookAlreadyBorrowedException extends RuntimeException {
    public BookAlreadyBorrowedException(String message) { super(message); }
}
