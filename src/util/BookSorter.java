package util;

import model.Book;

import java.util.ArrayList;
import java.util.List;

// Makes a sorted copy so the original library order stays the same.
public class BookSorter {
    public static List<Book> byTitle(List<Book> books) {
        List<Book> sortedBooks = new ArrayList<>(books);
        sortedBooks.sort(new BookTitleComparator());
        return sortedBooks;
    }

    public static List<Book> byAuthor(List<Book> books) {
        List<Book> sortedBooks = new ArrayList<>(books);
        sortedBooks.sort(new BookAuthorComparator());
        return sortedBooks;
    }
}
