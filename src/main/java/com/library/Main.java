package com.library;

import com.library.factory.BookFactory;
import com.library.model.*;
import com.library.observer.ConsoleNotificationObserver;
import com.library.repository.*;
import com.library.service.*;
import com.library.strategy.GenreBasedRecommendationStrategy;

public class Main {
    public static void main(String[] args) {
        BookRepository bookRepository = new InMemoryBookRepository();
        PatronRepository patronRepository = new InMemoryPatronRepository();
        BranchRepository branchRepository = new InMemoryBranchRepository();
        ReservationRepository reservationRepository = new InMemoryReservationRepository();

        BookService bookService = new BookService(bookRepository);
        PatronService patronService = new PatronService(patronRepository);
        InventoryService inventoryService = new InventoryService(bookRepository, branchRepository);
        ReservationService reservationService = new ReservationService(
                reservationRepository, patronRepository, bookRepository,
                new ConsoleNotificationObserver());
        LendingService lendingService = new LendingService(
                bookRepository, patronRepository, branchRepository, reservationService);
        RecommendationService recommendationService = new RecommendationService(
                bookRepository, patronRepository, new GenreBasedRecommendationStrategy());

        // Branches and patrons
        inventoryService.addBranch(new LibraryBranch("HYD", "Hyderabad Central"));
        inventoryService.addBranch(new LibraryBranch("SEC", "Secunderabad"));
        patronService.register(new Patron("P001", "Bharadwaj Patnala", "Bharadwaj@test.com"));
        patronService.register(new Patron("P002", "Vineeth", "Vineeth@test.com"));

        // Books
        Book java = BookFactory.create("B001", "Effective Java", "Joshua Bloch",
                "9780134685991", 2018, "Programming");
        Book cleanCode = BookFactory.create("B002", "Clean Code", "Robert C. Martin",
                "9780132350884", 2008, "Programming");
        Book history = BookFactory.create("B003", "India After Gandhi", "Ramachandra Guha",
                "9780330505543", 2007, "History");
        bookService.addBook(java);
        bookService.addBook(cleanCode);
        bookService.addBook(history);

        inventoryService.addCopies("HYD", java.getIsbn(), 1);
        inventoryService.addCopies("HYD", cleanCode.getIsbn(), 2);
        inventoryService.addCopies("SEC", history.getIsbn(), 2);

        System.out.println("=== LIBRARY MANAGEMENT SYSTEM ===");
        System.out.println("\nSearch results:");
        bookService.search("Effective").forEach(System.out::println);
        bookService.search("Martin").forEach(System.out::println);
        bookService.search("9780134685991").forEach(System.out::println);

        System.out.println("\nCheckout, reservation and return:");
        lendingService.checkout("P001", java.getIsbn(), "HYD");
        reservationService.reserve("P002", java.getIsbn(), "HYD");
        lendingService.returnBook("P001", java.getIsbn(), "HYD");
        lendingService.checkout("P002", java.getIsbn(), "HYD");

        System.out.println("\nTransfer copies and inventory:");
        inventoryService.transferCopies(history.getIsbn(), "SEC", "HYD", 1);
        inventoryService.printInventory("HYD");

        System.out.println("\nBorrowing history for P002:");
        lendingService.getHistory("P002").forEach(System.out::println);

        System.out.println("\nRecommendations for P002:");
        recommendationService.recommend("P002", 5).forEach(System.out::println);

        System.out.println("\nDemo completed.");
    }
}
