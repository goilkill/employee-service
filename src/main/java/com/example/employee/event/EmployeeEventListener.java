package com.example.employee.event;

import com.example.employee.kafka.EmployeeKafkaProducer;
import com.example.employee.metrics.EmployeeMetrics;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
public class EmployeeEventListener {

    private static final Logger log = LoggerFactory.getLogger(EmployeeEventListener.class);

    private final EmployeeKafkaProducer kafkaProducer;
    private final EmployeeMetrics employeeMetrics;

    public EmployeeEventListener(EmployeeKafkaProducer kafkaProducer, EmployeeMetrics employeeMetrics) {
        this.kafkaProducer = kafkaProducer;
        this.employeeMetrics = employeeMetrics;
    }

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void onEmployeeCreated(EmployeeCreatedEvent event) {
        log.info("Handling EmployeeCreatedEvent for id={}", event.getEmployee().getId());
        kafkaProducer.sendEmployee(event.getEmployee());
        employeeMetrics.incrementCreated();
    }
}
