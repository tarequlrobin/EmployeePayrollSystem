package com.tryneweveryweek.salaryservice.service;

import com.tryneweveryweek.salaryservice.dto.SalaryRequest;
import com.tryneweveryweek.salaryservice.dto.SalaryResponse;
import com.tryneweveryweek.salaryservice.entity.Salary;
import com.tryneweveryweek.salaryservice.repository.SalaryRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class SalaryService {

    private final SalaryRepository salaryRepository;

    @Transactional
    public SalaryResponse createOrGetSalary(SalaryRequest req) {
        return salaryRepository.findByEmployeeId(req.getEmployeeId())
                .map(this::toResponse)
                .orElseGet(() -> {
                    Salary s = Salary.builder()
                            .employeeId(req.getEmployeeId())
                            .employeeName(req.getEmployeeName())
                            .department(req.getDepartment())
                            .amount(req.getAmount())
                            .createdAt(LocalDateTime.now())
                            .build();
                    Salary saved = salaryRepository.save(s);
                    return toResponse(saved);
                });
    }

    public SalaryResponse findById(Long id) {
        Salary s = salaryRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Salary not found with id: " + id));
        return toResponse(s);
    }

    private SalaryResponse toResponse(Salary s) {
        return SalaryResponse.builder()
                .id(s.getId())
                .employeeId(s.getEmployeeId())
                .employeeName(s.getEmployeeName())
                .department(s.getDepartment())
                .amount(s.getAmount())
                .createdAt(s.getCreatedAt())
                .build();
    }
}

