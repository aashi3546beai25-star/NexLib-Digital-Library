package app;

import java.util.Scanner;

// Reads a whole line at a time from the terminal.
public class InputReader {
    private final Scanner scanner = new Scanner(System.in);

    public String read(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    public void close() {
        scanner.close();
    }
}
