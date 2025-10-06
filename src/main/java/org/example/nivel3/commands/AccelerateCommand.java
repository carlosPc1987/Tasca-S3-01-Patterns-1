package org.example.nivel3.commands;


import org.example.nivel3.interfaces.Command;
import org.example.nivel3.interfaces.Vehicle;

public class AccelerateCommand implements Command {
    private final Vehicle vehicle;

    public AccelerateCommand(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public void execute() {
        vehicle.accelerate();
    }
}