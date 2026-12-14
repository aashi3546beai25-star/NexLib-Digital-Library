package util;

import model.Book;
import model.BookStatus;

import java.util.List;

// Uses Stream API operations to count available and borrowed books.
public class BookReport {
    public static long count(List<Book> books, BookStatus wantedStatus) {
        return books.stream()
                .filter(book -> book.getStatus() == wantedStatus)
                .count();
    }
}
