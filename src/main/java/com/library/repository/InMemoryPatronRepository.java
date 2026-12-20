package com.library.repository;

import com.library.model.Patron;
import java.util.*;

public class InMemoryPatronRepository implements PatronRepository {

    private final Map<String, Patron> patrons = new HashMap<>();

    public void save(Patron patron) {
        patrons.put(patron.getId(), patron);
    }

    public Optional<Patron> findById(String id) {
        return Optional.ofNullable(patrons.get(id));
    }

}
