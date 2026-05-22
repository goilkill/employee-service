package com.example.employee.event;

import com.example.employee.entity.Employee;

public class EmployeeCreatedEvent {

    private final Employee employee;

    public EmployeeCreatedEvent(Employee employee) {
        this.employee = employee;
    }

    public Employee getEmployee() {
        return employee;
    }
}
