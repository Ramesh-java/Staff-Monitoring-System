package com.example.demo.service;

import com.example.demo.model.Violation;
import com.example.demo.repository.ViolationRepo;
import org.springframework.stereotype.Service;

@Service
public class ViolationService {

    private final ViolationRepo repo;
    public ViolationService(ViolationRepo repo) {
        this.repo = repo;
    }

    public Violation save(Violation violation) {
        return repo.save(violation);
    }
}
