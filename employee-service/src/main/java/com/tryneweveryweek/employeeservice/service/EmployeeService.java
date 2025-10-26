package com.tryneweveryweek.employeeservice.service;

import com.tryneweveryweek.employeeservice.entity.Employee;
import com.tryneweveryweek.employeeservice.event.EmployeeCreatedEvent;
import com.tryneweveryweek.employeeservice.repository.EmployeeRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final ApplicationEventPublisher publisher;

    public Employee save(Employee employee) {
        Employee saved = employeeRepository.save(employee);

        // Publish event — async listener will handle integration
        publisher.publishEvent(new EmployeeCreatedEvent(saved));

        return saved;
    }

    public List<Employee> findAll() {
        return employeeRepository.findAll();
    }

    public List<Employee> findByDepartment(String department) {
        return employeeRepository.findByDepartment(department);
    }

    public Employee findById(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Employee not found with id: " + id));
    }

    public void deleteById(Long id) {
        employeeRepository.deleteById(id);
    }
}
