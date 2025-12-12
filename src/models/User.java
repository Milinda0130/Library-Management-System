package models;

import java.util.ArrayList;
import java.util.List;
import patterns.events.Observer;

public class User implements Observer {
    private String id;
    private String name;
    private String type; 
    private List<Book> borrowedBooks;

    public User(String id, String name, String type) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.borrowedBooks = new ArrayList<>();
    }

    @Override
    public void update(String message) {
        System.out.println("Notification for " + name + ": " + message);
    }

    public void borrowBook(Book book) {
        borrowedBooks.add(book);
    }

    public void returnBook(Book book) {
        borrowedBooks.remove(book);
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public List<Book> getBorrowedBooks() {
        return borrowedBooks;
    }

    @Override
    public String toString() {
        return type + ": " + name + " (" + id + ")";
    }
}
