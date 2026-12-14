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

    public void update(Book book) throws SQLException {
        String sql = "UPDATE books SET title = ?, author = ?, status = ? WHERE id = ?";
        try (Connection connection = database.openDatabaseConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, book.getTitle());
            statement.setString(2, book.getAuthor());
            statement.setString(3, book.getStatus().name());
            statement.setString(4, book.getId());
            statement.executeUpdate();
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
