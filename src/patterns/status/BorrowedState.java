package patterns.status;

import models.Book;

public class BorrowedState implements BookState {
    @Override
    public void borrowBook(Book book) {
        System.out.println("Error: Book is currently borrowed.");
    }

    @Override
    public void returnBook(Book book) {
        System.out.println("Book returned successfully.");
      
        book.setState(new AvailableState());
    }

    @Override
    public void reserveBook(Book book) {
        System.out.println("Error: Cannot reserve a borrowed book directly (must be available).");
    }
}
