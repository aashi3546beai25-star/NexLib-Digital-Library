package database;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

// Creates the database and books table if they do not exist yet.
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
        }
    }
}
