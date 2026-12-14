package app;

import java.io.IOException;
import service.LibraryService;
import storage.BookCsvExporter;

// Exports the current database catalog to a CSV file.
public class ExportBooksAction {
    public void run(InputReader input, LibraryService service) throws IOException {
        new BookCsvExporter().write(service.allBooks());
        System.out.println("Books exported to books.csv.");
    }
}
