package patterns.ops;

import models.Book;
import models.User;
import patterns.billing.FacultyFineStrategy;
import patterns.billing.FineStrategy;
import patterns.billing.GuestFineStrategy;
import patterns.billing.StudentFineStrategy;
import patterns.status.AvailableState;
import patterns.status.BorrowedState;

public class ReturnBookCommand implements Command {
    private Book book;
    private User user;
    private int daysOverdue;

    public ReturnBookCommand(Book book, User user, int daysOverdue) {
        this.book = book;
        this.user = user;
        this.daysOverdue = daysOverdue;
    }

    @Override
    public void execute() {
        System.out.println("Executing Return Command for: " + book.getTitle());

        if (book.getState() instanceof BorrowedState) {
            book.returnBook(); 
            if (book.getState() instanceof AvailableState) {
                user.returnBook(book);

                
                if (daysOverdue > 0) {
                    calculateFine();
                }
            }
        } else {
            book.returnBook(); 
        }
    }

    private void calculateFine() {
        FineStrategy strategy;
        switch (user.getType().toLowerCase()) {
            case "student":
                strategy = new StudentFineStrategy();
                break;
            case "faculty":
                strategy = new FacultyFineStrategy();
                break;
            default:
                strategy = new GuestFineStrategy(); 
        }

        if (strategy != null) {
            double fine = strategy.calculateFine(daysOverdue);
            System.out.println("Fine calculated for " + user.getName() + ": $" + fine);
        }
    }
}
