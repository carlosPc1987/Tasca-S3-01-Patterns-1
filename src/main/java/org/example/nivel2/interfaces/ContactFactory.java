package org.example.nivel2.interfaces;


import org.example.nivel2.exceptions.InvalidFormatException;

public interface ContactFactory {

    Address createAddress(String street, String city, String postalCode);
    Phone createPhone(String rawNumber) throws InvalidFormatException;
}