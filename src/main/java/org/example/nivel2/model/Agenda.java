package org.example.nivel2.model;

import org.example.nivel2.interfaces.Address;
import org.example.nivel2.interfaces.Phone;

import java.util.ArrayList;
import java.util.List;

public class Agenda {
    private final List<String> entries = new ArrayList<>();

    public void addEntry(Address address, Phone phone) {
        entries.add(" .  " + address.getFullAddress() + " |  " + phone.getFormattedNumber());
    }

    public void listEntries() {
        if (entries.isEmpty()) {
            System.out.println("Agenda buida.");
        } else {
            entries.forEach(System.out::println);
        }
    }
}
