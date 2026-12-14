package exception;

// A clear error for a book ID that does not exist.
public class BookNotFoundException extends RuntimeException {
    public BookNotFoundException(String message) { super(message); }
}
