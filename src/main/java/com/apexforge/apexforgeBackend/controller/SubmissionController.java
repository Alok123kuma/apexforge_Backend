package com.apexforge.apexforgeBackend.controller;

import com.apexforge.apexforgeBackend.model.UserDetails;
import com.apexforge.apexforgeBackend.service.SubmissionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class SubmissionController {

    private final SubmissionService service;

    public SubmissionController(SubmissionService service) {
        this.service = service;
    }


    @PostMapping("/submissions")
    public ResponseEntity<UserDetails> create(@RequestBody UserDetails payload) {
        UserDetails saved = service.save(payload);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/submissions")
    public List<UserDetails> list() {
        return service.listAll();
    }
}
