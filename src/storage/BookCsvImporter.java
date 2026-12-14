package storage;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import model.Book;
import model.BookStatus;

// Reads simple comma-separated book rows from books.csv.
public class BookCsvImporter {
    public List<Book> read() throws IOException {
        List<Book> books = new ArrayList<>();
        Path file = Path.of("books.csv");
        if (!Files.exists(file)) {
            System.out.println("books.csv was not found. Export the catalog first.");
            return books;
        }

        try (BufferedReader reader = Files.newBufferedReader(file)) {
            String line = reader.readLine(); // Skip the heading row.
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",", -1);
                if (parts.length == 3) {
                    books.add(new Book(parts[0], parts[1], parts[2], BookStatus.AVAILABLE));
                } else {
                    System.out.println("Skipped an invalid CSV row.");
                }
            }
        }
        return books;
    }
}
