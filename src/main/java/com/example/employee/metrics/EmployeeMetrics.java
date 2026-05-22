package com.example.employee.metrics;

import com.example.employee.repository.EmployeeRepository;
import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.Gauge;
import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.stereotype.Component;

@Component
public class EmployeeMetrics {

    private final Counter employeesCreatedCounter;

    public EmployeeMetrics(MeterRegistry registry, EmployeeRepository repository) {
        this.employeesCreatedCounter = Counter.builder("employees_created_total")
                .description("Total number of employees created since startup")
                .register(registry);

        Gauge.builder("employees_total", repository, EmployeeRepository::count)
                .description("Current total number of employees in the database")
                .register(registry);
    }

    public void incrementCreated() {
        employeesCreatedCounter.increment();
    }
}
