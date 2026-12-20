package com.library.repository;

import com.library.model.Reservation;
import java.util.Optional;

public interface ReservationRepository {
    void add(Reservation reservation);
    boolean contains(String branchId, String isbn, String patronId);
    Optional<Reservation> pollNext(String branchId, String isbn);
}
