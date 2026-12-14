package util;

import model.Book;
import java.util.Locale;

import java.util.Map;

// Looks up a book ID in the library's map.
public class BookSearch {
    public static Book findById(Map<String, Book> books, String id) {
        if (id == null) {
            return null;
        }
        return books.get(id.trim().toUpperCase(Locale.ROOT));
    }
}
