package org.example.nivel2.application;

import org.example.nivel2.enums.Country;
import org.example.nivel2.exceptions.InvalidFormatException;
import org.example.nivel2.factories.ContactFactoryProvider;
import org.example.nivel2.interfaces.Address;
import org.example.nivel2.interfaces.ContactFactory;
import org.example.nivel2.interfaces.Phone;
import org.example.nivel2.model.Agenda;

import java.util.Scanner;

public class AgendaManager {
    private final Agenda agenda = new Agenda();
    private final Scanner scanner = new Scanner(System.in);

    public void run() throws InvalidFormatException {
        System.out.println(" Gestor Internacional d'Agenda");

        Country country = chooseCountry();
        ContactFactory factory = ContactFactoryProvider.getFactory(country);

        System.out.print("Introdueix carrer: ");
        String street = scanner.nextLine();
        System.out.print("Introdueix ciutat: ");
        String city = scanner.nextLine();
        System.out.print("Introdueix codi postal/ZIP: ");
        String postal = scanner.nextLine();
        System.out.print("Introdueix número de telèfon: ");
        String phoneRaw = scanner.nextLine();

        Phone phone = factory.createPhone(phoneRaw);
        Address address = factory.createAddress(street, city, postal);
        agenda.addEntry(address, phone);

        System.out.println("\n Agenda actual:");
        agenda.listEntries();
    }

    private Country chooseCountry() {
        System.out.println("1. Espanya\n2. USA");
        System.out.print("Tria país (1-2): ");
        int opt = Integer.parseInt(scanner.nextLine());
        return opt == 1 ? Country.SPAIN : Country.USA;
    }
}