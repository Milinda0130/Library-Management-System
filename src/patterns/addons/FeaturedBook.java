package patterns.addons;

import models.Book;

public class FeaturedBook extends BookDecorator {

    public FeaturedBook(Book book) {
        super(book);
        // We also update the internal flag of the book if we want logic consistency
        book.setFeatured(true);
    }

    @Override
    public String toString() {
        return "★ FEATURED ★ " + decoratedBook.toString();
    }
}
