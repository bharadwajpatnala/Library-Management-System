package com.library.repository;

import com.library.model.Book;
import java.util.*;

public class InMemoryBookRepository implements BookRepository {

    private final Map<String, Book> books = new HashMap<>();

    public void save(Book book)
    {
        books.put(book.getIsbn(), book);
    }

    public Optional<Book> findByIsbn(String isbn) {
        return Optional.ofNullable(books.get(isbn));
    }

    public Collection<Book> findAll() {
        return Collections.unmodifiableCollection(books.values());
    }

    public void deleteByIsbn(String isbn) {
        books.remove(isbn);
    }
}
