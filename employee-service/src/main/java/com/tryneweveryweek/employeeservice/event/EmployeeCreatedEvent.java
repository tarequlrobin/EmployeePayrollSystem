package com.tryneweveryweek.employeeservice.event;

import com.tryneweveryweek.employeeservice.entity.Employee;

public class EmployeeCreatedEvent {
    private final Employee employee;

    public EmployeeCreatedEvent(Employee employee) {
        this.employee = employee;
    }

    public Employee getEmployee() {
        return employee;
    }

    @Override
    public String toString() {
        return "EmployeeCreatedEvent{" +
                "employee=" + employee +
                '}';
    }
}
