package com.library.repository;

import com.library.model.LibraryBranch;
import java.util.Optional;

public interface BranchRepository {
    void save(LibraryBranch branch);
    Optional<LibraryBranch> findById(String id);
}
