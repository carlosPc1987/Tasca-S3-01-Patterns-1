package org.example.nivel2.factories;

import org.example.nivel2.enums.Country;
import org.example.nivel2.interfaces.ContactFactory;

public class ContactFactoryProvider {

    public static ContactFactory getFactory(Country country) {
        return switch (country) {
            case SPAIN -> new SpainContactFactory();
            case USA -> new USAContactFactory();
        };
    }
}