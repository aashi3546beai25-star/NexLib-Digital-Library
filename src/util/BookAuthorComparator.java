package util;

import java.util.Comparator;
import model.Book;

// Compares books by author name.
public class BookAuthorComparator implements Comparator<Book> {
    @Override
    public int compare(Book first, Book second) {
        return String.CASE_INSENSITIVE_ORDER.compare(first.getAuthor(), second.getAuthor());
    }
}
