package com.apexforge.apexforgeBackend.service;

import com.apexforge.apexforgeBackend.model.UserDetails;
import com.apexforge.apexforgeBackend.repository.SubmissionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SubmissionService {
    private final SubmissionRepository repo;

    public SubmissionService(SubmissionRepository repo) {
        this.repo = repo;
    }

    public UserDetails save(UserDetails s) {
        return repo.save(s);
    }

    public List<UserDetails> listAll() {
        return repo.findAll();
    }
}