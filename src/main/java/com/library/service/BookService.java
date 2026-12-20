package com.library.service;

import com.library.exception.LibraryException;
import com.library.model.Book;
import com.library.repository.BookRepository;
import java.util.*;
import java.util.logging.Logger;

public class BookService {
    private static final Logger LOGGER = Logger.getLogger(BookService.class.getName());
    private final BookRepository repository;
    public BookService(BookRepository repository) { this.repository = repository; }

    public void addBook(Book book) {
        if (repository.findByIsbn(book.getIsbn()).isPresent())
            throw new LibraryException("A book with ISBN " + book.getIsbn() + " already exists.");
        repository.save(book);
        LOGGER.info("Added book " + book.getIsbn());
    }
    public void updateBook(String isbn, String title, String author, int year, String genre) {
        Book book = getBook(isbn);
        book.updateDetails(title, author, year, genre);
        repository.save(book);
        LOGGER.info("Updated book " + isbn);
    }
    public void removeBook(String isbn) {
        getBook(isbn);
        repository.deleteByIsbn(isbn);
        LOGGER.info("Removed book " + isbn);
    }
    public List<Book> search(String query) {
        if (query == null) return Collections.emptyList();
        String q = query.toLowerCase(Locale.ROOT);
        List<Book> matches = new ArrayList<>();
        for (Book book : repository.findAll()) {
            if (book.getTitle().toLowerCase(Locale.ROOT).contains(q)
                    || book.getAuthor().toLowerCase(Locale.ROOT).contains(q)
                    || book.getIsbn().toLowerCase(Locale.ROOT).contains(q)) matches.add(book);
        }
        return matches;
    }
    public Book getBook(String isbn) {
        return repository.findByIsbn(isbn).orElseThrow(() -> new LibraryException("Book not found: " + isbn));
    }
    public Collection<Book> getAllBooks() { return repository.findAll(); }
}
