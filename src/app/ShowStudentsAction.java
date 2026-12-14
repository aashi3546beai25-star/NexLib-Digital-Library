package app;

import java.sql.SQLException;
import model.Student;
import service.LibraryService;

// Prints the sample students and their IDs.
public class ShowStudentsAction {
    public void run(InputReader input, LibraryService service) throws SQLException {
        for (Student student : service.allStudents()) {
            System.out.println(student);
        }
    }
}
