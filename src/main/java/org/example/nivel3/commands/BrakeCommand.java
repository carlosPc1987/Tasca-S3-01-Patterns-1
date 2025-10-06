package org.example.nivel3.commands;


import org.example.nivel3.interfaces.Command;
import org.example.nivel3.interfaces.Vehicle;

public class BrakeCommand implements Command {
    private final Vehicle vehicle;

    public BrakeCommand(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public void execute() {
        vehicle.brake();
    }
}