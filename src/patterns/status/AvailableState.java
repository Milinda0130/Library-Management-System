package patterns.status;

import models.Book;

public class AvailableState implements BookState {
    @Override
    public void borrowBook(Book book) {
        System.out.println("Book borrowed successfully.");
        book.setState(new BorrowedState());
    }

    @Override
    public void returnBook(Book book) {
        System.out.println("Book is already available.");
    }

    @Override
    public void reserveBook(Book book) {
        System.out.println("Book reserved successfully.");
        book.setState(new ReservedState());
    }
}
