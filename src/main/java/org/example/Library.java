package org.example;

public interface Library {
    String addBook(String title, String author);
    String addUser(String firstName, String lastName, String email, String phoneNumber);
    void rentBookToUser(String bookId, String userId);
    void removeBook(String bookId);
    void removeUser(String userId);
    void returnBookFromUser(String bookId, String userId);
}
