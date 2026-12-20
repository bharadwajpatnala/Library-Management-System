package com.library.service;

import com.library.exception.LibraryException;
import com.library.model.*;
import com.library.repository.*;
import com.library.strategy.RecommendationStrategy;
import java.util.*;

public class RecommendationService {
    private final BookRepository books;
    private final PatronRepository patrons;
    private final RecommendationStrategy strategy;
    public RecommendationService(BookRepository books, PatronRepository patrons, RecommendationStrategy strategy) {
        this.books = books; this.patrons = patrons; this.strategy = strategy;
    }
    public List<Book> recommend(String patronId, int limit) {
        if (limit <= 0) return Collections.emptyList();
        Patron patron = patrons.findById(patronId)
                .orElseThrow(() -> new LibraryException("Patron not found: " + patronId));
        return strategy.recommend(patron, books.findAll(), limit);
    }
}
