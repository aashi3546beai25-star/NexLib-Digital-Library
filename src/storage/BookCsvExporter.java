package storage;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import model.Book;

// Writes the catalog as a simple comma-separated text file.
public class BookCsvExporter {
    public void write(List<Book> books) throws IOException {
        try (BufferedWriter writer = Files.newBufferedWriter(Path.of("books.csv"))) {
            writer.write("id,title,author");
            writer.newLine();
            for (Book book : books) {
                writer.write(book.getId() + "," + book.getTitle() + "," + book.getAuthor());
                writer.newLine();
            }
        }
    }
}
