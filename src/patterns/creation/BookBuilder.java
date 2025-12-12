package patterns.creation;

import models.Book;

public class BookBuilder {
    private String id;
    private String title;
    private String author;

    public BookBuilder setId(String id) {
        this.id = id;
        return this;
    }

    public BookBuilder setTitle(String title) {
        this.title = title;
        return this;
    }

    public BookBuilder setAuthor(String author) {
        this.author = author;
        return this;
    }

    public Book build() {
        return new Book(id, title, author);
    }
}
