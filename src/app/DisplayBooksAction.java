package app;

import java.sql.SQLException;
import java.util.List;
import model.Book;
import service.LibraryService;
import util.BookSorter;

// Loads and prints the books in title order.
public class DisplayBooksAction {
    public void run(InputReader input, LibraryService service) throws SQLException {
        System.out.println("1. Sort by title   2. Sort by author");
        String sortChoice = input.read("Sort by: ");
        List<Book> books = sortChoice.equals("2")
                ? BookSorter.byAuthor(service.allBooks())
                : BookSorter.byTitle(service.allBooks());
        if (books.isEmpty()) {
            System.out.println("There are no books yet.");
            return;
        }
        for (Book book : books) {
            System.out.println(book);
        }
    }
}
