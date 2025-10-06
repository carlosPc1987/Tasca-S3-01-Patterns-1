package org.example.nivel2;


import org.example.nivel2.application.AgendaManager;
import org.example.nivel2.exceptions.InvalidFormatException;

public class Main {
    public static void main(String[] args) throws InvalidFormatException {
        new AgendaManager().run();
    }
}