package patterns.ops;

import models.Book;
import models.User;
import patterns.status.AvailableState;
import patterns.status.BorrowedState;

public class BorrowBookCommand implements Command {
    private Book book;
    private User user;

    public BorrowBookCommand(Book book, User user) {
        this.book = book;
        this.user = user;
    }

    @Override
    public void execute() {
        System.out.println("Executing Borrow Command for: " + book.getTitle());
        if (book.getState() instanceof AvailableState) {
            book.borrowBook(); 
            if (book.getState() instanceof BorrowedState) {
                user.borrowBook(book);
            }
        } else {
            book.borrowBook(); 
        }
    }
}
