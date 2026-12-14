package app;

import exception.BookAlreadyBorrowedException;
import exception.BookNotFoundException;
import exception.DuplicateBookException;
import model.Book;
import model.BookStatus;
import service.LibraryService;
import util.BookReport;
import util.BookSorter;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.List;

// Program starting point: reads choices and calls the matching action.
public class NexLibApp {
    public static void main(String[] args) {
        InputReader input = new InputReader();
        LibraryService service;
        try {
            service = new LibraryService(Paths.get("books.txt"));
        } catch (IOException exception) {
            System.out.println("Could not read books.txt: " + exception.getMessage());
            input.close();
            return;
        }

        Menu menu = new Menu();
        boolean running = true;
        while (running) {
            menu.show();
            String choice = input.read("Choose an option: ");
            try {
                switch (choice) {
                    case "1": add(input, service); break;
                    case "2": display(service); break;
                    case "3": search(input, service); break;
                    case "4": borrow(input, service); break;
                    case "5": giveBack(input, service); break;
                    case "6": remove(input, service); break;
                    case "7": report(service); break;
                    case "0":
                        service.save();
                        running = false;
                        System.out.println("Saved. Goodbye!");
                        break;
                    default: System.out.println("Choose a number from 0 to 7.");
                }
            } catch (DuplicateBookException | BookNotFoundException
                    | BookAlreadyBorrowedException | IllegalArgumentException
                    | IllegalStateException exception) {
                System.out.println("Notice: " + exception.getMessage());
            } catch (IOException exception) {
                System.out.println("Could not save books.txt: " + exception.getMessage());
            }
        }
        input.close();
    }

    private static void add(InputReader input, LibraryService service) throws IOException {
        String id = input.read("Book ID: ");
        String title = input.read("Title: ");
        String author = input.read("Author: ");
        service.addBook(id, title, author);
        System.out.println("Book added.");
    }

    private static void display(LibraryService service) {
        List<Book> books = BookSorter.byTitle(service.allBooks());
        if (books.isEmpty()) {
            System.out.println("There are no books yet.");
            return;
        }
        for (Book book : books) {
            System.out.println(book);
        }
    }

    private static void search(InputReader input, LibraryService service) {
        System.out.println(service.findBook(input.read("Book ID: ")));
    }

    private static void borrow(InputReader input, LibraryService service) throws IOException {
        service.borrowBook(input.read("Book ID to borrow: "));
        System.out.println("Book borrowed.");
    }

    private static void giveBack(InputReader input, LibraryService service) throws IOException {
        service.returnBook(input.read("Book ID to return: "));
        System.out.println("Book returned.");
    }

    private static void remove(InputReader input, LibraryService service) throws IOException {
        service.removeBook(input.read("Book ID to remove: "));
        System.out.println("Book removed.");
    }

    private static void report(LibraryService service) {
        List<Book> books = service.allBooks();
        long available = BookReport.count(books, BookStatus.AVAILABLE);
        long borrowed = BookReport.count(books, BookStatus.BORROWED);
        System.out.println("Total: " + (available + borrowed));
        System.out.println("Available: " + available);
        System.out.println("Borrowed: " + borrowed);
    }
}
