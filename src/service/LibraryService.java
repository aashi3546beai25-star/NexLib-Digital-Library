package service;

import exception.BookNotFoundException;
import exception.StudentNotFoundException;
import database.BookDatabase;
import model.Book;
import model.BookStatus;
import model.Student;

import java.sql.SQLException;
import java.util.List;

// Connects menu actions to the in-memory library and MySQL database.
public class LibraryService {
    private final Library library = new Library();
    private final BookDatabase database;

    public LibraryService(BookDatabase database) throws SQLException {
        this.database = database;
        for (Book book : database.findAll()) {
            library.add(book);
        }
    }

    public void addBook(String id, String title, String author) throws SQLException {
        Book book = new Book(id, title, author, BookStatus.AVAILABLE);
        library.add(book);
        try {
            database.insert(book);
        } catch (SQLException exception) {
            library.remove(book.getId());
            throw exception;
        }
    }

    public List<Book> allBooks() {
        return library.getAll();
    }

    public List<Student> allStudents() throws SQLException {
        return database.findAllStudents();
    }

    public Book findBook(String id) {
        Book book = library.find(id);
        if (book == null) {
            throw new BookNotFoundException("No book has that ID.");
        }
        return book;
    }

    public void borrowBook(String id, String studentId) throws SQLException {
        Book book = findBook(id);
        if (!database.studentExists(studentId.trim().toUpperCase())) {
            throw new StudentNotFoundException("That student ID was not found. Choose option 10 to see IDs.");
        }
        book.borrow();
        try {
            database.recordBorrow(book, studentId.trim().toUpperCase());
        } catch (SQLException exception) {
            book.giveBack();
            throw exception;
        }
    }

    public void returnBook(String id) throws SQLException {
        Book book = findBook(id);
        book.giveBack();
        try {
            database.recordReturn(book);
        } catch (SQLException exception) {
            book.borrow();
            throw exception;
        }
    }

    public void removeBook(String id) throws SQLException {
        Book book = findBook(id);
        library.remove(id);
        try {
            database.delete(id);
        } catch (SQLException exception) {
            library.add(book);
            throw exception;
        }
    }
}
