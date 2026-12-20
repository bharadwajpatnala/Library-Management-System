package com.library.observer;

import com.library.model.Book;
import com.library.model.Patron;
import java.util.logging.Logger;

/** Observer Pattern: receives notification when a reserved book is returned. */
public class ConsoleNotificationObserver implements AvailabilityObserver {
    private static final Logger LOGGER = Logger.getLogger(ConsoleNotificationObserver.class.getName());

    public void onBookAvailable(Book book, Patron patron, String branchName) {
        String message = "Notification to " + patron.getEmail() + ": " + book.getTitle()
                + " is now available at " + branchName + ".";
        System.out.println(message);
        LOGGER.info(message);
    }
}
