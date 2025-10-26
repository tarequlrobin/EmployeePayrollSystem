package com.tryneweveryweek.salaryservice.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "salaries", uniqueConstraints =
        {@UniqueConstraint(columnNames = {"employeeId"})})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Salary {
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
