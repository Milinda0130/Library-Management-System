package patterns.status;

import models.Book;

public interface BookState {
    void borrowBook(Book book);
    void returnBook(Book book);
    void reserveBook(Book book);
}
