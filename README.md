# Library Management System

A Java 8-compatible console application demonstrating a layered Library Management System.

## Project structure

```text
LibraryManagementSystem/
├── pom.xml
├── README.md
└── src/
    └── main/
        └── java/
            └── com/library/
                ├── Main.java
                ├── model/
                │   ├── Book.java
                │   ├── Patron.java
                │   ├── BorrowingRecord.java
                │   ├── LibraryBranch.java
                │   └── Reservation.java
                ├── repository/
                │   ├── BookRepository.java
                │   ├── InMemoryBookRepository.java
                │   ├── PatronRepository.java
                │   ├── InMemoryPatronRepository.java
                │   ├── BranchRepository.java
                │   ├── InMemoryBranchRepository.java
                │   ├── ReservationRepository.java
                │   └── InMemoryReservationRepository.java
                ├── service/
                │   ├── BookService.java
                │   ├── PatronService.java
                │   ├── LendingService.java
                │   ├── InventoryService.java
                │   ├── ReservationService.java
                │   └── RecommendationService.java
                ├── factory/
                │   └── BookFactory.java
                ├── observer/
                │   ├── AvailabilityObserver.java
                │   └── ConsoleNotificationObserver.java
                ├── strategy/
                │   ├── RecommendationStrategy.java
                │   └── GenreBasedRecommendationStrategy.java
                └── exception/
                    └── LibraryException.java
```

## Features
- Add, update, remove and search books by title, author or ISBN.
- Register patrons and update member information.
- Checkout and return books with borrowing history.
- Track available copies at each branch and transfer copies.
- FIFO book reservations and availability notifications.
- Genre-based recommendations from borrowing history.
- Logging using `java.util.logging` (built into the JDK).

## OOP, SOLID and patterns
- Encapsulation: private model fields and controlled update methods.
- Abstraction and polymorphism: repository, observer and recommendation interfaces.
- Factory Pattern: `BookFactory`.
- Observer Pattern: `AvailabilityObserver` and `ConsoleNotificationObserver`.
- Strategy Pattern: `RecommendationStrategy` and `GenreBasedRecommendationStrategy`.
- SRP: separate model, repository, service, factory, observer and strategy packages.
- OCP/DIP: services depend on repository abstractions; recommendation and notification behavior use interfaces.
- ISP: interfaces have focused responsibilities.
- LSP: concrete repository/strategy/observer implementations can substitute their interfaces.

## Collections
`HashMap` stores books, patrons, branches and reservation queues; `ArrayList` stores borrowing history; `HashSet` prevents duplicate recommendation results; `ArrayDeque` implements FIFO reservation queues.

## Run
Requirements: JDK 8+ and Maven 3.6+.

```bash
mvn clean compile
mvn exec:java -Dexec.mainClass=com.library.Main
```

Import as an existing Maven project in IntelliJ IDEA/Eclipse, then run `com.library.Main`.

## Class diagram

```mermaid
classDiagram
    class Book
    class Patron
    class BorrowingRecord
    class LibraryBranch
    class Reservation
    class BookRepository {
      <<interface>>
      save()
      findByIsbn()
      findAll()
      deleteByIsbn()
    }
    class InMemoryBookRepository
    class PatronRepository {
      <<interface>>
    }
    class BranchRepository {
      <<interface>>
    }
    class ReservationRepository {
      <<interface>>
    }
    class BookService
    class PatronService
    class LendingService
    class InventoryService
    class ReservationService
    class RecommendationService
    class BookFactory
    class AvailabilityObserver {
      <<interface>>
      onBookAvailable()
    }
    class ConsoleNotificationObserver
    class RecommendationStrategy {
      <<interface>>
      recommend()
    }
    class GenreBasedRecommendationStrategy

    BookRepository <|.. InMemoryBookRepository
    PatronRepository <|.. InMemoryPatronRepository
    BranchRepository <|.. InMemoryBranchRepository
    ReservationRepository <|.. InMemoryReservationRepository
    BookService --> BookRepository
    PatronService --> PatronRepository
    LendingService --> BookRepository
    LendingService --> PatronRepository
    LendingService --> BranchRepository
    LendingService --> ReservationService
    InventoryService --> BranchRepository
    ReservationService --> ReservationRepository
    AvailabilityObserver <|.. ConsoleNotificationObserver
    RecommendationStrategy <|.. GenreBasedRecommendationStrategy
    RecommendationService --> RecommendationStrategy
    Patron "1" o-- "*" BorrowingRecord
    BookFactory ..> Book : creates
```

## Notes
This educational implementation uses in-memory repositories. Data is lost when the application exits. A production version should add database persistence, authentication, due dates, overdue handling and concurrency control.
