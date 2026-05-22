package com.example.employee.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class RandomUserResponse {

    private List<Result> results;

    public List<Result> getResults() { return results; }
    public void setResults(List<Result> results) { this.results = results; }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Result {
        private Name name;
        private String email;
        private String phone;
        private Location location;

        public Name getName() { return name; }
        public String getEmail() { return email; }
        public String getPhone() { return phone; }
        public Location getLocation() { return location; }

        public void setName(Name name) { this.name = name; }
        public void setEmail(String email) { this.email = email; }
        public void setPhone(String phone) { this.phone = phone; }
        public void setLocation(Location location) { this.location = location; }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Name {
        private String first;
        private String last;

        public String getFirst() { return first; }
        public String getLast() { return last; }

        public void setFirst(String first) { this.first = first; }
        public void setLast(String last) { this.last = last; }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Location {
        private String city;
        private String country;

        public String getCity() { return city; }
        public String getCountry() { return country; }

        public void setCity(String city) { this.city = city; }
        public void setCountry(String country) { this.country = country; }
    }
}
