package exception;

// A clear error for duplicate IDs.
public class DuplicateBookException extends RuntimeException {
    public DuplicateBookException(String message) { super(message); }
}
