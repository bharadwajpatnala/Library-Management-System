package com.library.model;

import java.util.HashMap;
import java.util.Map;

public class LibraryBranch {
    private final String id;
    private final String name;
    private final Map<String, Integer> availableCopies = new HashMap<>();

    public LibraryBranch(String id, String name) {
        if (id == null || id.trim().isEmpty() || name == null || name.trim().isEmpty())
            throw new IllegalArgumentException("Branch ID and name are required.");
        this.id = id; this.name = name;
    }

    public String getId() { return id; }

    public String getName() { return name; }

    public int getAvailableCopies(String isbn) { return availableCopies.getOrDefault(isbn, 0); }

    public Map<String, Integer> getInventory() { return new HashMap<>(availableCopies); }

    public void addCopies(String isbn, int quantity) {
        if (quantity <= 0) throw new IllegalArgumentException("Quantity must be positive.");
        availableCopies.put(isbn, getAvailableCopies(isbn) + quantity);
    }

    public void removeCopies(String isbn, int quantity) {
        if (quantity <= 0 || getAvailableCopies(isbn) < quantity)
            throw new IllegalStateException("Insufficient available copies.");
        availableCopies.put(isbn, getAvailableCopies(isbn) - quantity);
    }
}
