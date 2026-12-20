package com.library.model;

import java.time.LocalDate;

public class BorrowingRecord {
    private final String isbn;
    private final String bookTitle;
    private final String branchId;
    private final LocalDate checkoutDate;
    private LocalDate returnDate;

    public BorrowingRecord(Book book, String branchId) {
        this.isbn = book.getIsbn();
        this.bookTitle = book.getTitle();
        this.branchId = branchId;
        this.checkoutDate = LocalDate.now();
    }

    public String getIsbn()
    {
        return isbn;
    }

    public String getBranchId()
    {
        return branchId;
    }

    public boolean isActive()
    {
        return returnDate == null;
    }

    public void markReturned() {
        if (!isActive()) throw new IllegalStateException("This borrowing record is already closed.");
        returnDate = LocalDate.now();
    }

    @Override
    public String toString() {
        return bookTitle + " | branch=" + branchId + " | checkout=" + checkoutDate
                + " | return=" + (returnDate == null ? "Not returned" : returnDate);
    }
}
