package org.example.nivel1.model;

import java.util.ArrayList;
import java.util.List;

public class Undo {
    private static Undo instance;
    private final List<String> history;

    private Undo() {
        history = new ArrayList<>();
    }

    public static Undo getInstance() {
        if (instance == null) {
            instance = new Undo();
        }
        return instance;
    }

    public void addCommand(String command) {
        history.add(command);
    }

    public void undoCommand() {
        if (!history.isEmpty()) {
            history.remove(history.size() - 1);
            System.out.println("ELiminada ultima entrada a Historial");
        } else {
            System.out.println("No hay comandos para eliminar.");
        }
    }

    public void listHistory() {
        if (history.isEmpty()) {
            System.out.println("Historial vacío.");
        } else {
            System.out.println("Historial de comandos:");
            for (int i = 0; i < history.size(); i++) {
                System.out.println((i + 1) + ". " + history.get(i));
            }
        }
    }
}
