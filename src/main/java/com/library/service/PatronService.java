package com.library.service;

import com.library.exception.LibraryException;
import com.library.model.Patron;
import com.library.repository.PatronRepository;
import java.util.logging.Logger;

public class PatronService {
    private static final Logger LOGGER = Logger.getLogger(PatronService.class.getName());
    private final PatronRepository repository;
    public PatronService(PatronRepository repository) { this.repository = repository; }
    public void register(Patron patron) {
        if (repository.findById(patron.getId()).isPresent())
            throw new LibraryException("Patron already exists: " + patron.getId());
        repository.save(patron);
        LOGGER.info("Registered patron " + patron.getId());
    }
    public void update(String id, String name, String email) {
        Patron patron = getPatron(id);
        patron.updateInformation(name, email);
        repository.save(patron);
        LOGGER.info("Updated patron " + id);
    }
    public Patron getPatron(String id) {
        return repository.findById(id).orElseThrow(() -> new LibraryException("Patron not found: " + id));
    }
}
