package org.example.nivel1.application;

import org.example.nivel1.enums.Option;
import org.example.nivel1.exceptions.InvalidOptionException;
import org.example.nivel1.model.Undo;

import java.util.Scanner;


public class UndoManager {
    private final Undo undo = Undo.getInstance();
    private final Scanner scanner = new Scanner(System.in);

    public void run() {
        boolean running = true;

        while (running) {
            printMenu();
            try {
                Option option = readOption();
                switch (option) {
                    case ADD -> addCommand();
                    case UNDO -> undo.undoCommand();
                    case HISTORY -> undo.listHistory();
                    case EXIT -> {
                        System.out.println("Finalizando el programa...");
                        running = false;
                    }
                }
            } catch (InvalidOptionException e) {
                System.err.println(e.getMessage());
            }
        }
        scanner.close();
    }

    private void printMenu() {
        System.out.println("\n MENÚ:");
        System.out.println("1. Añadir comando");
        System.out.println("2. Eliminar última");
        System.out.println("3. Ver historial");
        System.out.println("4. Salir");
    }

    private Option readOption() throws InvalidOptionException {
        System.out.print("Selecciona una opción: ");
        String input = scanner.nextLine();
        try {
            int value = Integer.parseInt(input);
            return Option.fromInt(value);
        } catch (Exception e) {
            throw new InvalidOptionException("Opción inválida. Usa números entre 1 y 4.");
        }
    }

    private void addCommand() {
        System.out.print("Escribe la comanda a añadir: ");
        String command = scanner.nextLine();
        if (command.isBlank()) {
            System.out.println("La comanda no puede estar vacía.");
        } else {
            undo.addCommand(command);
            System.out.println(" Comanda añadida.");
        }
    }
}