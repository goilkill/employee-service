package com.example.employee.exception;

public class EmployeeAlreadyExistsException extends RuntimeException {

    public EmployeeAlreadyExistsException(String firstName, String lastName) {
        super("Employee with name '%s %s' already exists".formatted(firstName, lastName));
    }
}
