package com.tryneweveryweek.salaryservice.dto;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SalaryRequest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ID coming from employee-service
    @Column(nullable = false)
    private Long employeeId;

    private String employeeName;

    private String department;

    // gross or base salary
    @Column(nullable = false)
    private Double amount;

    private LocalDateTime createdAt;
}
