package org.example;

import static org.junit.jupiter.api.Assertions.*;

class LibraryImplTest {

    @org.junit.jupiter.api.Test
    void addBook() {
        //given - dane wejściowe do testu
        LibraryImpl testLibrary = new LibraryImpl();
        //when - w tym miejscu wywołujemy metodę testowaną [addBook]
        String testBookId = testLibrary.addBook("testTitle", "testAuthor");
        //then - w tym miejscu znajduje się assert przeprowadzający test
        assertEquals(1, testLibrary.books.size());
        assertTrue(testLibrary.books.containsKey(testBookId));
        assertFalse(testLibrary.books.containsKey(null));
        assertNotEquals(2, testLibrary.books.size());
        assertNotEquals(0, testLibrary.books.size());
    }

    @org.junit.jupiter.api.Test
    void addUser() {
        //given
        LibraryImpl testLibrary = new LibraryImpl();
        //when
        String testUserId = testLibrary.addUser("testFirstName", "testLastName", "testEmail", "123456789");
        //then
        assertEquals(1, testLibrary.users.size());
        assertTrue(testLibrary.users.containsKey(testUserId));
    }

    @org.junit.jupiter.api.Test
    void rentBookToUser() {
        //given
        //when
        //then
    }

    @org.junit.jupiter.api.Test
    void removeBook() {
        //given
        //when
        //then
    }

    @org.junit.jupiter.api.Test
    void removeUser() {
        //given
        //when
        //then
    }

    @org.junit.jupiter.api.Test
    void returnBookFromUser() {
        //given
        //when
        //then
    }
}