package org.example.nivel2.model;

import org.example.nivel2.interfaces.Address;

public class USAddress implements Address {
    private final String street;
    private final String city;
    private final String zipCode;

    public USAddress(String street, String city, String zipCode) {
        this.street = street;
        this.city = city;
        this.zipCode = zipCode;
    }

    @Override
    public String getFullAddress() {
        return street + ", " + city + " " + zipCode + ", USA";
    }
}
