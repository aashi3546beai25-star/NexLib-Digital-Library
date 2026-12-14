package database;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

// Creates the database, tables, and beginner sample rows if needed.
public class DatabaseSetup {
    public void createDatabaseAndTable() throws SQLException {
        DatabaseConnection database = new DatabaseConnection();
        try (Connection connection = database.openServerConnection();
             Statement statement = connection.createStatement()) {
            statement.executeUpdate("CREATE DATABASE IF NOT EXISTS " + DatabaseConfig.DATABASE_NAME);
        }

        String sql = "CREATE TABLE IF NOT EXISTS books ("
                + "id VARCHAR(30) PRIMARY KEY, "
                + "title VARCHAR(200) NOT NULL, "
                + "author VARCHAR(150) NOT NULL, "
                + "status VARCHAR(20) NOT NULL)";
        try (Connection connection = database.openDatabaseConnection();
             Statement statement = connection.createStatement()) {
            statement.executeUpdate(sql);
            statement.executeUpdate("CREATE TABLE IF NOT EXISTS students ("
                    + "student_id VARCHAR(20) PRIMARY KEY, "
                    + "name VARCHAR(100) NOT NULL)");
            statement.executeUpdate("CREATE TABLE IF NOT EXISTS loans ("
                    + "book_id VARCHAR(30) PRIMARY KEY, "
                    + "student_id VARCHAR(20) NOT NULL, "
                    + "FOREIGN KEY (book_id) REFERENCES books(id), "
                    + "FOREIGN KEY (student_id) REFERENCES students(student_id))");
        }
        addSampleBooksIfEmpty();
        addSampleStudentsIfEmpty();
    }

    private boolean isTableEmpty(String tableName) throws SQLException {
        String sql = "SELECT COUNT(*) FROM " + tableName;
        try (Connection connection = new DatabaseConnection().openDatabaseConnection();
             Statement statement = connection.createStatement();
             ResultSet results = statement.executeQuery(sql)) {
            results.next();
            return results.getInt(1) == 0;
        }
    }

    private void addSampleBooksIfEmpty() throws SQLException {
        if (isTableEmpty("books")) {
            String sql = "INSERT INTO books (id, title, author, status) VALUES "
                    + "('B101', 'Java Basics', 'A. Writer', 'AVAILABLE'), "
                    + "('B102', 'Clean Code', 'Robert Martin', 'AVAILABLE'), "
                    + "('B103', 'Learning SQL', 'Alan Beaulieu', 'AVAILABLE')";
            try (Connection connection = new DatabaseConnection().openDatabaseConnection();
                 Statement statement = connection.createStatement()) {
                statement.executeUpdate(sql);
            }
        }
    }

    private void addSampleStudentsIfEmpty() throws SQLException {
        if (isTableEmpty("students")) {
            String sql = "INSERT INTO students (student_id, name) VALUES "
                    + "('STU101', 'Asha'), ('STU102', 'Ravi'), ('STU103', 'Mina')";
            try (Connection connection = new DatabaseConnection().openDatabaseConnection();
                 Statement statement = connection.createStatement()) {
                statement.executeUpdate(sql);
            }
        }
    }
}
