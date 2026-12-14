package util;

import model.Book;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

// Makes a sorted copy so the original library order stays the same.
public class BookSorter {
    public static List<Book> byTitle(List<Book> books) {
        List<Book> sortedBooks = new ArrayList<>(books);
        sortedBooks.sort(Comparator.comparing(Book::getTitle, String.CASE_INSENSITIVE_ORDER));
        return sortedBooks;
    }
}
