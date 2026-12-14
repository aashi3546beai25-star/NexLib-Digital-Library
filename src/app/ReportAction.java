package app;

import model.Book;
import service.LibraryService;
import util.CatalogAuditTask;

// Starts a small background audit and prints its results.
public class ReportAction {
    public void run(InputReader input, LibraryService service) {
        CatalogAuditTask audit = new CatalogAuditTask(service.allBooks());
        audit.start();
        try {
            audit.join();
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
            System.out.println("The report was interrupted.");
            return;
        }
        System.out.println("Total: " + (audit.getAvailableCount() + audit.getBorrowedCount()));
        System.out.println("Available: " + audit.getAvailableCount());
        System.out.println("Borrowed: " + audit.getBorrowedCount());
    }
}
