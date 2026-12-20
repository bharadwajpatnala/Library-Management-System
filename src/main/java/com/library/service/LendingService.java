package com.library.service;

import com.library.exception.LibraryException;
import com.library.model.*;
import com.library.repository.*;
import java.util.List;
import java.util.logging.Logger;

public class LendingService {
    private static final Logger LOGGER = Logger.getLogger(LendingService.class.getName());
    private final BookRepository books;
    private final PatronRepository patrons;
    private final BranchRepository branches;
    private final ReservationService reservationService;
    public LendingService(BookRepository books, PatronRepository patrons, BranchRepository branches,
                          ReservationService reservationService) {
        this.books = books; this.patrons = patrons; this.branches = branches;
        this.reservationService = reservationService;
    }
    public void checkout(String patronId, String isbn, String branchId) {
        Patron patron = findPatron(patronId);
        Book book = findBook(isbn);
        LibraryBranch branch = findBranch(branchId);
        if (branch.getAvailableCopies(isbn) <= 0)
            throw new LibraryException("Book is not available at branch " + branchId);
        branch.removeCopies(isbn, 1);
        patron.addBorrowingRecord(new BorrowingRecord(book, branchId));
        LOGGER.info("Checked out " + isbn + " to " + patronId);
    }
    public void returnBook(String patronId, String isbn, String branchId) {
        Patron patron = findPatron(patronId);
        findBook(isbn);
        LibraryBranch branch = findBranch(branchId);
        BorrowingRecord activeRecord = null;
        for (BorrowingRecord record : patron.getBorrowingHistory()) {
            if (record.getIsbn().equals(isbn) && record.isActive()) { activeRecord = record; break; }
        }
        if (activeRecord == null) throw new LibraryException("No active borrowing record for this patron and ISBN.");
        if (!activeRecord.getBranchId().equals(branchId))
            throw new LibraryException("Return the book to the branch from which it was borrowed.");
        activeRecord.markReturned();
        branch.addCopies(isbn, 1);
        LOGGER.info("Returned " + isbn + " from " + patronId);
        reservationService.notifyNext(isbn, branchId, branch.getName());
    }
    public List<BorrowingRecord> getHistory(String patronId) { return findPatron(patronId).getBorrowingHistory(); }
    private Book findBook(String isbn) {
        return books.findByIsbn(isbn).orElseThrow(() -> new LibraryException("Book not found: " + isbn));
    }
    private Patron findPatron(String id) {
        return patrons.findById(id).orElseThrow(() -> new LibraryException("Patron not found: " + id));
    }
    private LibraryBranch findBranch(String id) {
        return branches.findById(id).orElseThrow(() -> new LibraryException("Branch not found: " + id));
    }
}
