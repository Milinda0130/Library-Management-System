package patterns.status;

import models.Book;

public class ReservedState implements BookState {
    @Override
    public void borrowBook(Book book) {
        System.out.println("Error: Book is reserved for someone else.");
    }

    @Override
    public void returnBook(Book book) {
        System.out.println("Error: Book is not borrowed, it is reserved.");
    }

    @Override
    public void reserveBook(Book book) {
        System.out.println("Error: Book is already reserved.");
    }

    public void releaseReservation(Book book) {
        System.out.println("Reservation released.");
        book.setState(new AvailableState());
    }
}
