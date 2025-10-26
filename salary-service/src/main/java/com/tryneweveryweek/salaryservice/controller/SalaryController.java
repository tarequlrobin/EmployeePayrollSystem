package com.tryneweveryweek.salaryservice.controller;

import com.tryneweveryweek.salaryservice.dto.SalaryRequest;
import com.tryneweveryweek.salaryservice.dto.SalaryResponse;
import com.tryneweveryweek.salaryservice.service.SalaryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/salaries")
@RequiredArgsConstructor
public class SalaryController {

    private final SalaryService salaryService;

    // Idempotent create endpoint: returns existing salary if present
    @PostMapping
    public ResponseEntity<SalaryResponse> create(@Valid @RequestBody SalaryRequest req) {
        SalaryResponse res = salaryService.createOrGetSalary(req);
        return ResponseEntity.ok(res);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SalaryResponse> getOne(@PathVariable Long id) {
        return ResponseEntity.ok(salaryService.findById(id));
    }
}