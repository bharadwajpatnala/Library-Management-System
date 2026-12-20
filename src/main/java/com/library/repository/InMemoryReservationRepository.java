package com.library.repository;

import com.library.model.Reservation;
import java.util.*;

public class InMemoryReservationRepository implements ReservationRepository {
    private final Map<String, Deque<Reservation>> queues = new HashMap<>();

    private String key(String branchId, String isbn) {
        return branchId + "::" + isbn;
    }

    public void add(Reservation reservation) {
        queues.computeIfAbsent(key(reservation.getBranchId(), reservation.getIsbn()), k -> new ArrayDeque<>())
                .addLast(reservation);
    }
    public boolean contains(String branchId, String isbn, String patronId) {
        Deque<Reservation> queue = queues.get(key(branchId, isbn));
        if (queue == null) return false;
        for (Reservation r : queue) if (r.getPatronId().equals(patronId)) return true;
        return false;
    }

    public Optional<Reservation> pollNext(String branchId, String isbn) {
        Deque<Reservation> queue = queues.get(key(branchId, isbn));
        if (queue == null || queue.isEmpty()) return Optional.empty();
        return Optional.of(queue.removeFirst());
    }
}
