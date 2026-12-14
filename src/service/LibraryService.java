package service;

import exception.BookNotFoundException;
import model.Book;
import model.BookStatus;
import storage.BookStorage;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

// Connects menu actions to the library and saves changes to a file.
public class LibraryService {
    private final Library library = new Library();
    private final BookStorage storage;

    public LibraryService(Path file) throws IOException {
        storage = new BookStorage(file);
        for (Book book : storage.load()) {
            library.add(book);
        }
    }

    public void addBook(String id, String title, String author) throws IOException {
        library.add(new Book(id, title, author, BookStatus.AVAILABLE));
        storage.save(library.getAll());
    }

    public List<Book> allBooks() {
        return library.getAll();
    }

    public Book findBook(String id) {
        Book book = library.find(id);
        if (book == null) {
            throw new BookNotFoundException("No book has that ID.");
        }
        return book;
    }

    public void borrowBook(String id) throws IOException {
        findBook(id).borrow();
        storage.save(library.getAll());
    }

    public void returnBook(String id) throws IOException {
        findBook(id).giveBack();
        storage.save(library.getAll());
    }

    public void removeBook(String id) throws IOException {
        library.remove(id);
        storage.save(library.getAll());
    }

    public void save() throws IOException {
        storage.save(library.getAll());
    }
}
