package org.example;

import java.util.HashMap;

public class LibraryImpl implements Library {

    HashMap<String, Book> books;
    HashMap<String, User> users;
    HashMap<String, String> rentedBooks;

    @Override
    public String addBook(String title, String author) {
        Book book = new Book(title, author);
        books.put(book.getIsbn(), book);
        return book.getIsbn();
    }

    @Override
    public String addUser(String firstName, String lastName, String email, String phoneNumber) {
        User user = new User(firstName, lastName, email, phoneNumber);
        users.put(user.getUserId(), user);
        return user.getUserId();
    }

    @Override
    public void rentBookToUser(String bookId, String userId) {
        rentedBooks.put(bookId, userId);
    }

    @Override
    public void removeBook(String bookId) {
        books.remove(bookId);
    }

    @Override
    public void removeUser(String userId) {
        users.remove(userId);
    }

    @Override
    public void returnBookFromUser(String bookId) {
        rentedBooks.remove(bookId);
    }
}
