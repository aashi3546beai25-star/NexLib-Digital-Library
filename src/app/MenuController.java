package app;

import java.sql.SQLException;
import java.io.IOException;
import service.LibraryService;

// A switch statement connects each menu number to one action class.
public class MenuController {
    public boolean runChoice(String choice, InputReader input, LibraryService service)
            throws SQLException, IOException {
        switch (choice) {
            case "1": new AddBookAction().run(input, service); break;
            case "2": new DisplayBooksAction().run(input, service); break;
            case "3": new SearchBookAction().run(input, service); break;
            case "4": new BorrowBookAction().run(input, service); break;
            case "5": new ReturnBookAction().run(input, service); break;
            case "6": new RemoveBookAction().run(input, service); break;
            case "7": new ReportAction().run(input, service); break;
            case "8": new ExportBooksAction().run(input, service); break;
            case "9": new ImportBooksAction().run(input, service); break;
            case "10": new ShowStudentsAction().run(input, service); break;
            case "0":
                System.out.println("Goodbye!");
                return false;
            default: System.out.println("Choose a number from 0 to 10.");
        }
        return true;
    }
}
