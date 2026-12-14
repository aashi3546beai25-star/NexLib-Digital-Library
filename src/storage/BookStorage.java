package storage;

import model.Book;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

// Reads book rows from a text file and writes them back when changed.
public class BookStorage {
    private final Path file;

    public BookStorage(Path file) {
        this.file = file;
    }

    public List<Book> load() throws IOException {
        List<Book> loadedBooks = new ArrayList<>();
        if (!Files.exists(file)) {
            return loadedBooks;
        }
        try (BufferedReader reader = Files.newBufferedReader(file)) {
            String line;
            while ((line = reader.readLine()) != null) {
                try {
                    loadedBooks.add(Book.fromDataLine(line));
                } catch (IllegalArgumentException exception) {
                    System.out.println("Skipped an invalid row in books.txt.");
                }
            }
        }
        return loadedBooks;
    }

    public void save(List<Book> books) throws IOException {
        try (BufferedWriter writer = Files.newBufferedWriter(file)) {
            for (Book book : books) {
                writer.write(book.toDataLine());
                writer.newLine();
            }
        }
    }
}
