package com.library.service;

import com.library.exception.LibraryException;
import com.library.model.*;
import com.library.repository.*;
import java.util.logging.Logger;

public class InventoryService {
    private static final Logger LOGGER = Logger.getLogger(InventoryService.class.getName());
    private final BookRepository books;
    private final BranchRepository branches;
    public InventoryService(BookRepository books, BranchRepository branches) {
        this.books = books; this.branches = branches;
    }
    public void addBranch(LibraryBranch branch) {
        if (branches.findById(branch.getId()).isPresent())
            throw new LibraryException("Branch already exists: " + branch.getId());
        branches.save(branch);
    }
    public void addCopies(String branchId, String isbn, int quantity) {
        requireBook(isbn);
        getBranch(branchId).addCopies(isbn, quantity);
    }
    public void transferCopies(String isbn, String fromId, String toId, int quantity) {
        requireBook(isbn);
        if (fromId.equals(toId)) throw new LibraryException("Source and destination branches must differ.");
        LibraryBranch from = getBranch(fromId);
        LibraryBranch to = getBranch(toId);
        from.removeCopies(isbn, quantity);
        to.addCopies(isbn, quantity);
        LOGGER.info("Transferred " + quantity + " copies of " + isbn + " from " + fromId + " to " + toId);
    }
    public LibraryBranch getBranch(String id) {
        return branches.findById(id).orElseThrow(() -> new LibraryException("Branch not found: " + id));
    }
    public void printInventory(String branchId) {
        LibraryBranch branch = getBranch(branchId);
        System.out.println("Branch: " + branch.getName());
        for (Book book : books.findAll())
            System.out.println(book.getTitle() + " | ISBN=" + book.getIsbn()
                    + " | available=" + branch.getAvailableCopies(book.getIsbn()));
    }
    private void requireBook(String isbn) {
        if (!books.findByIsbn(isbn).isPresent()) throw new LibraryException("Book not found: " + isbn);
    }
}
