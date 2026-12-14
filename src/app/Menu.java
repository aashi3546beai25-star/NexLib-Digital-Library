package app;

// Prints the numbered choices for the terminal user.
public class Menu {
    public void show() {
        System.out.println();
        System.out.println("=== NexLib College Library ===");
        System.out.println("1. Add a book");
        System.out.println("2. Display all books");
        System.out.println("3. Search by book ID");
        System.out.println("4. Borrow a book");
        System.out.println("5. Return a book");
        System.out.println("6. Remove an available book");
        System.out.println("7. Show library report");
        System.out.println("8. Export books to CSV");
        System.out.println("9. Import books from CSV");
        System.out.println("10. Show students and their IDs");
        System.out.println("0. Exit");
    }
}
