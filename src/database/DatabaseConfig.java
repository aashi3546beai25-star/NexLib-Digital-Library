package database;

// Put the username and password for your local MySQL account here.
public class DatabaseConfig {
    public static final String SERVER_URL = "jdbc:mysql://localhost:3306/";
    public static final String DATABASE_NAME = "nexlib";
    public static final String DATABASE_URL = SERVER_URL + DATABASE_NAME;

    public static final String USERNAME = "root";
    public static final String PASSWORD = "";
}
