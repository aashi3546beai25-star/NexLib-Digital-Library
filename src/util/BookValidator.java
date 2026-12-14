package util;

// Keeps the simple rules for text entered for a book.
public class BookValidator {
    public static String check(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be empty.");
        }
        String cleanValue = value.trim();
        if (cleanValue.contains(",")) {
            throw new IllegalArgumentException(fieldName + " cannot contain a comma in this simple CSV project.");
        }
        return cleanValue;
    }
}
