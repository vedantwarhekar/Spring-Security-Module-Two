package com.secritytwo.springsecurity.api.response;

import lombok.Data;

@Data
public class ApiResponse {

        private int id;
        private String name;
        private String username;
        private String email;
        private Address address;
        private String phone;
        private String website;
        private Company company;

        // Getters and setters
}
@Data
class Address {
    private String street;
    private String suite;
    private String city;
    private String zipcode;
    private Geo geo;

    // Getters and setters
}

@Data
class Company {
    private String name;
    private String catchPhrase;
    private String bs;

    // Getters and setters
}

@Data
class Geo {
    private String lat;
    private String lng;

    // Getters and setters
}
