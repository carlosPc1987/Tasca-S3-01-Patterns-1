package org.example.nivel1.enums;

public enum Option {
    ADD(1),
    UNDO(2),
    HISTORY(3),
    EXIT(4);

    private final int value;

    Option(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public static Option fromInt(int value) {
        for (Option op : Option.values()) {
            if (op.getValue() == value) {
                return op;
            }
        }
        throw new IllegalArgumentException("Opción inválida: " + value);
    }
}