package com.library.factory;

import com.library.model.Book;

/** Factory Pattern: centralizes construction of Book objects. */
public final class BookFactory {
    private BookFactory() { }
    public static Book create(String id, String title, String author, String isbn, int year, String genre) {
        return new Book(id, title, author, isbn, year, genre);
    }
}
