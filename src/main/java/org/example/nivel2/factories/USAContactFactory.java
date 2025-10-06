package org.example.nivel2.factories;

import org.example.nivel2.exceptions.InvalidFormatException;
import org.example.nivel2.interfaces.Address;
import org.example.nivel2.interfaces.ContactFactory;
import org.example.nivel2.interfaces.Phone;
import org.example.nivel2.model.USAddress;
import org.example.nivel2.model.USPhone;

public class USAContactFactory implements ContactFactory {

    @Override
    public Address createAddress(String street, String city, String zipCode) {
        return new USAddress(street, city, zipCode);
    }

    @Override
    public Phone createPhone(String rawNumber) throws InvalidFormatException {
        return new USPhone(rawNumber);
    }
}