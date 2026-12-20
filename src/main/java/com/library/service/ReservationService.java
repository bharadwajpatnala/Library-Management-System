package com.library.service;

import com.library.exception.LibraryException;
import com.library.model.*;
import com.library.observer.AvailabilityObserver;
import com.library.repository.*;
import java.util.Optional;
import java.util.logging.Logger;

public class ReservationService {
    private static final Logger LOGGER = Logger.getLogger(ReservationService.class.getName());
    private final ReservationRepository reservations;
    private final PatronRepository patrons;
    private final BookRepository books;
    private final AvailabilityObserver observer;
    public ReservationService(ReservationRepository reservations, PatronRepository patrons,
                               BookRepository books, AvailabilityObserver observer) {
        this.reservations = reservations; this.patrons = patrons; this.books = books; this.observer = observer;
    }
    public void reserve(String patronId, String isbn, String branchId) {
        Patron patron = findPatron(patronId);
        if (!books.findByIsbn(isbn).isPresent()) throw new LibraryException("Book not found: " + isbn);
        if (reservations.contains(branchId, isbn, patronId))
            throw new LibraryException("Patron already has a reservation for this book.");
        reservations.add(new Reservation(patronId, isbn, branchId));
        LOGGER.info("Reservation placed by " + patron.getId() + " for ISBN " + isbn);
    }
    public void notifyNext(String isbn, String branchId, String branchName) {
        Optional<Reservation> next = reservations.pollNext(branchId, isbn);
        if (!next.isPresent()) return;
        Reservation reservation = next.get();
        Patron patron = findPatron(reservation.getPatronId());
        Book book = books.findByIsbn(isbn).orElseThrow(() -> new LibraryException("Book not found: " + isbn));
        observer.onBookAvailable(book, patron, branchName);
    }
    private Patron findPatron(String id) {
        return patrons.findById(id).orElseThrow(() -> new LibraryException("Patron not found: " + id));
    }
}
