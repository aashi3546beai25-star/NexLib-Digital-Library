package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// Opens a connection to the NexLib database on the local MySQL server.
public class DatabaseConnection {
    public Connection openServerConnection() throws SQLException {
        return DriverManager.getConnection(
                DatabaseConfig.SERVER_URL,
                DatabaseConfig.USERNAME,
                DatabaseConfig.password());
    }

    public Connection openDatabaseConnection() throws SQLException {
        return DriverManager.getConnection(
                DatabaseConfig.DATABASE_URL,
                DatabaseConfig.USERNAME,
                DatabaseConfig.password());
    }
}
