package com.tryneweveryweek.salaryservice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SalaryResponse {
    private Long id;
    private Long employeeId;
    private String employeeName;
    private String department;
    private Double amount;
    private LocalDateTime createdAt;
}
