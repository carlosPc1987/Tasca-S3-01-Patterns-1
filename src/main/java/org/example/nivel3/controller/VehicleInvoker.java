package org.example.nivel3.controller;

import org.example.nivel3.interfaces.Command;


public class VehicleInvoker {
    private Command command;

    public void setCommand(Command command) {
        this.command = command;
    }

    public void run() {
        if (command != null) {
            command.execute();
        }
    }
}