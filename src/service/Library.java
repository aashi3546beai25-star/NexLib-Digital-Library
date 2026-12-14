package service;

import exception.BookNotFoundException;
import exception.DuplicateBookException;
import model.Book;
import model.BookStatus;
import util.BookSearch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Keeps all books in a list and a map for ID searches.
public class Library {
    private final List<Book> books = new ArrayList<>();
    private final Map<String, Book> booksById = new HashMap<>();

    public void add(Book book) {
        if (booksById.containsKey(book.getId())) {
            throw new DuplicateBookException("That book ID is already used.");
        }
        books.add(book);
        booksById.put(book.getId(), book);
    }

    public Book find(String id) {
        return BookSearch.findById(booksById, id);
    }

    public List<Book> getAll() {
        return new ArrayList<>(books);
    }

    public void remove(String id) {
        Book book = find(id);
        if (book == null) {
            throw new BookNotFoundException("No book has that ID.");
        }
        if (book.getStatus() == BookStatus.BORROWED) {
            throw new IllegalStateException("Return the book before removing it.");
        }
        books.remove(book);
        booksById.remove(book.getId());
    }
}
