package util;

// Keeps the simple rules for text entered for a book.
public class BookValidator {
    public static String check(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be empty.");
        }
        return value.trim();
    }
}
