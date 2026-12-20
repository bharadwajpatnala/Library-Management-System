package com.library.repository;

import com.library.model.LibraryBranch;
import java.util.*;

public class InMemoryBranchRepository implements BranchRepository {

    private final Map<String, LibraryBranch> branches = new HashMap<>();

    public void save(LibraryBranch branch) {
        branches.put(branch.getId(), branch);
    }

    public Optional<LibraryBranch> findById(String id) {
        return Optional.ofNullable(branches.get(id));
    }

}
