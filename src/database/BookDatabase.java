package database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import model.Book;
import model.BookStatus;
import model.Student;

// This class sends simple SQL commands to add, read, change, or remove books.
public class BookDatabase {
    private final DatabaseConnection database = new DatabaseConnection();

    public List<Book> findAll() throws SQLException {
        List<Book> books = new ArrayList<>();
        String sql = "SELECT id, title, author, status FROM books";
        try (Connection connection = database.openDatabaseConnection();
             Statement statement = connection.createStatement();
             ResultSet results = statement.executeQuery(sql)) {
            while (results.next()) {
                books.add(new Book(
                        results.getString("id"),
                        results.getString("title"),
                        results.getString("author"),
                        BookStatus.valueOf(results.getString("status"))));
            }
        }
        return books;
    }

    public void insert(Book book) throws SQLException {
        String sql = "INSERT INTO books (id, title, author, status) VALUES (?, ?, ?, ?)";
        try (Connection connection = database.openDatabaseConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, book.getId());
            statement.setString(2, book.getTitle());
            statement.setString(3, book.getAuthor());
            statement.setString(4, book.getStatus().name());
            statement.executeUpdate();
        }
    }

    public List<Student> findAllStudents() throws SQLException {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT student_id, name FROM students";
        try (Connection connection = database.openDatabaseConnection();
             Statement statement = connection.createStatement();
             ResultSet results = statement.executeQuery(sql)) {
            while (results.next()) {
                students.add(new Student(
                        results.getString("student_id"),
                        results.getString("name")));
            }
        }
        return students;
    }

    public boolean studentExists(String studentId) throws SQLException {
        String sql = "SELECT student_id FROM students WHERE student_id = ?";
        try (Connection connection = database.openDatabaseConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, studentId);
            try (ResultSet results = statement.executeQuery()) {
                return results.next();
            }
        }
    }

    public void recordBorrow(Book book, String studentId) throws SQLException {
        String updateBook = "UPDATE books SET status = 'BORROWED' WHERE id = ?";
        String addLoan = "INSERT INTO loans (book_id, student_id) VALUES (?, ?)";
        try (Connection connection = database.openDatabaseConnection()) {
            connection.setAutoCommit(false);
            try (PreparedStatement update = connection.prepareStatement(updateBook);
                 PreparedStatement loan = connection.prepareStatement(addLoan)) {
                update.setString(1, book.getId());
                update.executeUpdate();
                loan.setString(1, book.getId());
                loan.setString(2, studentId);
                loan.executeUpdate();
                connection.commit();
            } catch (SQLException exception) {
                connection.rollback();
                throw exception;
            }
        }
    }

    public void recordReturn(Book book) throws SQLException {
        String updateBook = "UPDATE books SET status = 'AVAILABLE' WHERE id = ?";
        String removeLoan = "DELETE FROM loans WHERE book_id = ?";
        try (Connection connection = database.openDatabaseConnection()) {
            connection.setAutoCommit(false);
            try (PreparedStatement update = connection.prepareStatement(updateBook);
                 PreparedStatement loan = connection.prepareStatement(removeLoan)) {
                update.setString(1, book.getId());
                update.executeUpdate();
                loan.setString(1, book.getId());
                loan.executeUpdate();
                connection.commit();
            } catch (SQLException exception) {
                connection.rollback();
                throw exception;
            }
        }
    }

    public void delete(String id) throws SQLException {
        String sql = "DELETE FROM books WHERE id = ?";
        try (Connection connection = database.openDatabaseConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, id);
            statement.executeUpdate();
        }
    }
}
