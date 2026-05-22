package com.example.employee.dto;

import com.example.employee.entity.Employee;

public class EmployeeResponse {

    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String city;
    private String country;

    public static EmployeeResponse from(Employee employee) {
        EmployeeResponse response = new EmployeeResponse();
        response.id = employee.getId();
        response.firstName = employee.getFirstName();
        response.lastName = employee.getLastName();
        response.email = employee.getEmail();
        response.phone = employee.getPhone();
        response.city = employee.getCity();
        response.country = employee.getCountry();
        return response;
    }

    public Long getId() { return id; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getCity() { return city; }
    public String getCountry() { return country; }
}
