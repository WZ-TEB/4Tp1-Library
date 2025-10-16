package org.example;

import java.util.UUID;

public class Book {
    private String title;
    private String author;
    private final String isbn;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.isbn = UUID.randomUUID().toString();
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getIsbn() {
        return isbn;
    }
}
