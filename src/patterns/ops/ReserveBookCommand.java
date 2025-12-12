package patterns.ops;

import models.Book;
import models.User;
import patterns.status.AvailableState;

public class ReserveBookCommand implements Command {
    private Book book;
    private User user;

    public ReserveBookCommand(Book book, User user) {
        this.book = book;
        this.user = user;
    }

    @Override
    public void execute() {
        System.out.println("Executing Reserve Command for: " + book.getTitle());
        if (book.getState() instanceof AvailableState) {
            book.reserveBook();
        } else {
            book.reserveBook(); 
        }
    }
}
