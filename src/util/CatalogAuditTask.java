package util;

import java.util.List;
import model.Book;
import model.BookStatus;

// Counts book availability in a separate thread for the library report.
public class CatalogAuditTask extends Thread {
    private final List<Book> books;
    private long availableCount;
    private long borrowedCount;

    public CatalogAuditTask(List<Book> books) {
        this.books = books;
    }

    public void run() {
        availableCount = BookReport.count(books, BookStatus.AVAILABLE);
        borrowedCount = BookReport.count(books, BookStatus.BORROWED);
    }

    public long getAvailableCount() {
        return availableCount;
    }

    public long getBorrowedCount() {
        return borrowedCount;
    }
}
