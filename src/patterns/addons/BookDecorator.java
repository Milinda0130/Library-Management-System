package patterns.addons;

import models.Book;

public abstract class BookDecorator extends Book {
    protected Book decoratedBook;

    public BookDecorator(Book book) {
        super(book.getId(), book.getTitle(), book.getAuthor());
        this.decoratedBook = book;
    }

    @Override
    public String toString() {
        return decoratedBook.toString();
    }
}
