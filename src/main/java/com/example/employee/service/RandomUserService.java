package com.example.employee.service;

import com.example.employee.dto.CreateEmployeeRequest;
import com.example.employee.dto.RandomUserResponse;
import com.example.employee.exception.EmployeeAlreadyExistsException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class RandomUserService {

    private static final Logger log = LoggerFactory.getLogger(RandomUserService.class);
    private static final String RANDOM_USER_API = "https://randomuser.me/api/";

    private final RestTemplate restTemplate;
    private final EmployeeService employeeService;

    public RandomUserService(RestTemplate restTemplate, EmployeeService employeeService) {
        this.restTemplate = restTemplate;
        this.employeeService = employeeService;
    }

    public void createRandomEmployee() {
        log.info("Fetching random user from {}", RANDOM_USER_API);
        try {
            RandomUserResponse response = restTemplate.getForObject(RANDOM_USER_API, RandomUserResponse.class);
            if (response == null || response.getResults() == null || response.getResults().isEmpty()) {
                log.warn("Empty response from randomuser.me");
                return;
            }

            RandomUserResponse.Result result = response.getResults().get(0);
            CreateEmployeeRequest request = buildRequest(result);
            if (request.getFirstName() == null || request.getLastName() == null) {
                log.warn("Skipping random employee: name fields are missing");
                return;
            }
            employeeService.createEmployee(request);
            log.info("Random employee created: {} {}", request.getFirstName(), request.getLastName());
        } catch (EmployeeAlreadyExistsException e) {
            log.warn("Scheduled job skipped: {}", e.getMessage());
        } catch (Exception e) {
            log.error("Failed to create random employee", e);
        }
    }

    private CreateEmployeeRequest buildRequest(RandomUserResponse.Result result) {
        CreateEmployeeRequest request = new CreateEmployeeRequest();
        if (result.getName() != null) {
            request.setFirstName(result.getName().getFirst());
            request.setLastName(result.getName().getLast());
        }
        request.setEmail(result.getEmail());
        request.setPhone(result.getPhone());
        if (result.getLocation() != null) {
            request.setCity(result.getLocation().getCity());
            request.setCountry(result.getLocation().getCountry());
        }
        return request;
    }
}
