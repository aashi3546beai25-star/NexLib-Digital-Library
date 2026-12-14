package app;

import exception.DuplicateBookException;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import model.Book;
import service.LibraryService;
import storage.BookCsvImporter;

// Reads books.csv and adds each book to the MySQL catalog.
public class ImportBooksAction {
    public void run(InputReader input, LibraryService service) throws IOException, SQLException {
        List<Book> books = new BookCsvImporter().read();
        int added = 0;
        for (Book book : books) {
            try {
                service.addBook(book.getId(), book.getTitle(), book.getAuthor());
                added++;
            } catch (DuplicateBookException exception) {
                System.out.println("Skipped duplicate ID: " + book.getId());
            }
        }
        System.out.println("Imported " + added + " book(s).");
    }
}
