package com.library.observer;

import com.library.model.Book;
import com.library.model.Patron;

public interface AvailabilityObserver {
    void onBookAvailable(Book book, Patron patron, String branchName);
}
