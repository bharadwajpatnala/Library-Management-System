package com.library.model;

import java.time.LocalDate;

public class Reservation {
    private final String patronId;
    private final String isbn;
    private final String branchId;
    private final LocalDate reservationDate = LocalDate.now();

    public Reservation(String patronId, String isbn, String branchId) {
        this.patronId = patronId; this.isbn = isbn; this.branchId = branchId;
    }

    public String getPatronId() { return patronId; }

    public String getIsbn() { return isbn; }

    public String getBranchId() { return branchId; }

    public LocalDate getReservationDate() { return reservationDate; }
}
