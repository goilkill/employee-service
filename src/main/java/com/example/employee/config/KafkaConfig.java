package com.example.employee.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaConfig {

    @Bean
    public NewTopic employeeDataTopic() {
        return TopicBuilder.name("employee.service.employeeData")
                .partitions(1)
                .replicas(1)
                .build();
    }
}
