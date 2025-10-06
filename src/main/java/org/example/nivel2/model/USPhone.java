package org.example.nivel2.model;

import org.example.nivel2.exceptions.InvalidFormatException;
import org.example.nivel2.interfaces.Phone;

public class USPhone implements Phone {
    private final String number;

    public USPhone(String number) throws InvalidFormatException {
        if (!number.matches("\\d{3}-\\d{3}-\\d{4}")) {
            throw new InvalidFormatException("Formato esperado: XXX-XXX-XXXX.");
        }
        this.number = number;
    }

    @Override
    public String getFormattedNumber() {
        return "+1 " + number;
    }
}
