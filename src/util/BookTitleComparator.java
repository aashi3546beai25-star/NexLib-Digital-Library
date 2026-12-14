package util;

import java.util.Comparator;
import model.Book;

// Compares books by title, ignoring uppercase and lowercase differences.
public class BookTitleComparator implements Comparator<Book> {
    @Override
    public int compare(Book first, Book second) {
        return String.CASE_INSENSITIVE_ORDER.compare(first.getTitle(), second.getTitle());
    }
}
