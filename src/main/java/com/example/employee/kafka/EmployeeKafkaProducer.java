package com.example.employee.kafka;

import com.example.employee.entity.Employee;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class EmployeeKafkaProducer {

    private static final Logger log = LoggerFactory.getLogger(EmployeeKafkaProducer.class);
    private static final String TOPIC = "employee.service.employeeData";

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;

    public EmployeeKafkaProducer(KafkaTemplate<String, String> kafkaTemplate, ObjectMapper objectMapper) {
        this.kafkaTemplate = kafkaTemplate;
        this.objectMapper = objectMapper;
    }

    public void sendEmployee(Employee employee) {
        try {
            String payload = objectMapper.writeValueAsString(employee);
            kafkaTemplate.send(TOPIC, String.valueOf(employee.getId()), payload)
                    .whenComplete((result, ex) -> {
                        if (ex != null) {
                            log.error("Failed to send employee id={} to Kafka topic {}", employee.getId(), TOPIC, ex);
                        } else {
                            log.info("Employee id={} sent to topic {}, offset={}",
                                    employee.getId(), TOPIC, result.getRecordMetadata().offset());
                        }
                    });
        } catch (JsonProcessingException e) {
            log.error("Failed to serialize employee id={}", employee.getId(), e);
        }
    }
}
