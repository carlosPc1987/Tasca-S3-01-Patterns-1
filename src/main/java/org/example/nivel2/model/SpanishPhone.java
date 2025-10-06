package org.example.nivel2.model;

import org.example.nivel2.exceptions.InvalidFormatException;
import org.example.nivel2.interfaces.Phone;

public class SpanishPhone implements Phone {
    private final String number;

    public SpanishPhone(String number) throws InvalidFormatException {
        if (!number.matches("\\d{9}")) {
            throw new InvalidFormatException("El número debe tener 9 dígitos para España.");
        }
        this.number = number;
    }

    @Override
    public String getFormattedNumber() {
        return "+34 " + number;
    }
}