package app;

import database.BookDatabase;
import database.DatabaseSetup;
import exception.BookAlreadyBorrowedException;
import exception.BookNotFoundException;
import exception.DuplicateBookException;
import exception.StudentNotFoundException;
import service.LibraryService;
import java.io.IOException;
import java.sql.SQLException;

// Program starting point: reads choices and calls the matching action.
public class NexLibApp {
    public static void main(String[] args) {
        InputReader input = new InputReader();
        LibraryService service;
        try {
            new DatabaseSetup().createDatabaseAndTable();
            service = new LibraryService(new BookDatabase());
        } catch (SQLException exception) {
            System.out.println("Could not connect to MySQL: " + exception.getMessage());
            System.out.println("Check MySQL, the JDBC connector, and your database settings.");
            input.close();
            return;
        }

        Menu menu = new Menu();
        MenuController controller = new MenuController();
        boolean running = true;
        while (running) {
            menu.show();
            String choice = input.read("Choose an option: ");
            try {
                running = controller.runChoice(choice, input, service);
            } catch (DuplicateBookException | BookNotFoundException
                    | BookAlreadyBorrowedException | StudentNotFoundException | IllegalArgumentException
                    | IllegalStateException exception) {
                System.out.println("Notice: " + exception.getMessage());
            } catch (SQLException exception) {
                System.out.println("Database operation failed: " + exception.getMessage());
            } catch (IOException exception) {
                System.out.println("CSV file operation failed: " + exception.getMessage());
            }
        }
        input.close();
    }
}
