package com.tryneweveryweek.employeeservice.listener;

import com.tryneweveryweek.employeeservice.config.SalaryServiceProperties;
import com.tryneweveryweek.employeeservice.dto.SalaryRequest;
import com.tryneweveryweek.employeeservice.event.EmployeeCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
@RequiredArgsConstructor
public class EmployeeCreatedListener {

    private static final Logger log = LoggerFactory.getLogger(EmployeeCreatedListener.class);

    private final RestTemplate restTemplate;
    private final SalaryServiceProperties props;

    @Async
    @EventListener
    public void onEmployeeCreated(EmployeeCreatedEvent event) {
        var employee = event.getEmployee();
        log.info("Received EmployeeCreatedEvent for {}", employee.getName());

        SalaryRequest request = SalaryRequest.builder()
                .employeeId(employee.getId())
                .employeeName(employee.getName())
                .department(employee.getDepartment())
                .amount(employee.getBaseSalary())
                .build();

        try {
            restTemplate.postForEntity(props.getUrl(), request, Void.class);
            log.info("Salary created successfully for employee {}", employee.getId());
        } catch (Exception ex) {
            log.error("Failed to call salary-service for employee {}: {}", employee.getId(), ex.getMessage());
            // You could enqueue or persist the failed request here for later retry
        }
    }
}
