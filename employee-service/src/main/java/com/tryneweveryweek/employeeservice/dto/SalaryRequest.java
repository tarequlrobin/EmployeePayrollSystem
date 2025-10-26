package com.tryneweveryweek.employeeservice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SalaryRequest {
    private Long employeeId;
    private String employeeName;
    private String department;
    private Double amount;
}
