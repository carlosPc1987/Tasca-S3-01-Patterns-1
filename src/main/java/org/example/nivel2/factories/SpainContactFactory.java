package org.example.nivel2.factories;

import org.example.nivel2.exceptions.InvalidFormatException;
import org.example.nivel2.interfaces.Address;
import org.example.nivel2.interfaces.Phone;
import org.example.nivel2.model.SpanishAddress;
import org.example.nivel2.model.SpanishPhone;




import org.example.nivel2.interfaces.ContactFactory;

public class SpainContactFactory implements ContactFactory {
    public Address createAddress(String street, String city, String postalCode) {
        return new SpanishAddress(street, city, postalCode);
    }

    public Phone createPhone(String rawNumber) {
        try {
            return new SpanishPhone(rawNumber);
        } catch (InvalidFormatException e) {
            throw new RuntimeException(e);
        }
    }
}
