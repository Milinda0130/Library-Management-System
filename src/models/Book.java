package models;

import patterns.status.AvailableState;
import patterns.status.BookState;

public class Book {
    private String id;
    private String title;
    private String author;
    private boolean isFeatured;
    private BookState state;

    public Book(String id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.state = new AvailableState(); 
        this.isFeatured = false;
    }

    public void setState(BookState state) {
        this.state = state;
    }

    public BookState getState() {
        return state;
    }

    public void borrowBook() {
        state.borrowBook(this);
    }

    public void returnBook() {
        state.returnBook(this);
    }

    public void reserveBook() {
        state.reserveBook(this);
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isFeatured() {
        return isFeatured;
    }

    public void setFeatured(boolean featured) {
        isFeatured = featured;
    }

    @Override
    public String toString() {
        return "Book (" + id + "): " + title + " by " + author + " ["
                + state.getClass().getSimpleName().replace("State", "") + "]";
    }
}
