package com.example.employee.scheduler;

import com.example.employee.service.RandomUserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class EmployeeScheduler {

    private static final Logger log = LoggerFactory.getLogger(EmployeeScheduler.class);

    private final RandomUserService randomUserService;

    public EmployeeScheduler(RandomUserService randomUserService) {
        this.randomUserService = randomUserService;
    }

    @Scheduled(cron = "0 0 0 * * *")
    public void createDailyEmployee() {
        log.info("Starting daily employee creation job");
        randomUserService.createRandomEmployee();
    }
}
