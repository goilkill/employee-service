package com.example.employee.service;

import com.example.employee.dto.CreateEmployeeRequest;
import com.example.employee.entity.Employee;
import com.example.employee.event.EmployeeCreatedEvent;
import com.example.employee.exception.EmployeeAlreadyExistsException;
import com.example.employee.exception.EmployeeNotFoundException;
import com.example.employee.repository.EmployeeRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EmployeeService {

    private static final Logger log = LoggerFactory.getLogger(EmployeeService.class);

    private final EmployeeRepository employeeRepository;
    private final ApplicationEventPublisher eventPublisher;

    public EmployeeService(EmployeeRepository employeeRepository, ApplicationEventPublisher eventPublisher) {
        this.employeeRepository = employeeRepository;
        this.eventPublisher = eventPublisher;
    }

    @Transactional
    public Employee createEmployee(CreateEmployeeRequest request) {
        if (employeeRepository.existsByFirstNameAndLastName(request.getFirstName(), request.getLastName())) {
            throw new EmployeeAlreadyExistsException(request.getFirstName(), request.getLastName());
        }

        Employee employee = Employee.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .phone(request.getPhone())
                .city(request.getCity())
                .country(request.getCountry())
                .build();

        Employee saved = employeeRepository.save(employee);
        log.info("Created employee id={}, name={} {}", saved.getId(), saved.getFirstName(), saved.getLastName());
        eventPublisher.publishEvent(new EmployeeCreatedEvent(saved));
        return saved;
    }

    public Employee getEmployee(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException(id));
    }
}
