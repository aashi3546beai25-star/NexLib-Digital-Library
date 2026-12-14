package model;

import exception.BookAlreadyBorrowedException;
import util.BookValidator;

// One Book object stores one book's information and current status.
public class Book {
    private final String id;
    private final String title;
    private final String author;
    private BookStatus status;

    public Book(String id, String title, String author, BookStatus status) {
        this.id = BookValidator.check(id, "Book ID").toUpperCase();
        this.title = BookValidator.check(title, "Title");
        this.author = BookValidator.check(author, "Author");
        this.status = status;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public BookStatus getStatus() { return status; }

    public void borrow() {
        if (status == BookStatus.BORROWED) {
            throw new BookAlreadyBorrowedException("This book is already borrowed.");
        }
        status = BookStatus.BORROWED;
    }

    public void giveBack() {
        if (status == BookStatus.AVAILABLE) {
            throw new IllegalStateException("This book is already available.");
        }
        status = BookStatus.AVAILABLE;
    }

    @Override
    public String toString() {
        return id + " | " + title + " | " + author + " | " + status;
    }
}
