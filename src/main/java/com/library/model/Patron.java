package com.library.model;

import java.util.*;

public class Patron {
    private final String id;
    private String name;
    private String email;
    private final List<BorrowingRecord> borrowingHistory = new ArrayList<>();

    public Patron(String id, String name, String email) {
        this.id = required(id, "Patron ID");
        this.name = required(name, "Name");
        this.email = required(email, "Email");
    }

    private String required(String value, String field) {
        if (value == null || value.trim().isEmpty()) throw new IllegalArgumentException(field + " is required.");
        return value;
    }

    public String getId() { return id; }

    public String getName() { return name; }

    public String getEmail() { return email; }

    public List<BorrowingRecord> getBorrowingHistory() {
        return Collections.unmodifiableList(borrowingHistory);
    }

    public void updateInformation(String name, String email) {
        this.name = required(name, "Name");
        this.email = required(email, "Email");
    }

    public void addBorrowingRecord(BorrowingRecord record) { borrowingHistory.add(record); }

    @Override
    public String toString() { return id + " - " + name + " (" + email + ")"; }
}
