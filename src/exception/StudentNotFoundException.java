package exception;

// Shown when a borrow request uses an ID that is not in the students table.
public class StudentNotFoundException extends RuntimeException {
    public StudentNotFoundException(String message) {
        super(message);
    }
}
