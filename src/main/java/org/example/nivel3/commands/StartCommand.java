package org.example.nivel3.comands;

import org.example.nivel3.comands.StartCommand;
import org.example.nivel3.interfaces.Command;
import org.example.nivel3.interfaces.Vehicle;

public class StartCommand implements Command {
    private Vehicle vehicle;

    public StartCommand(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public void execute() {
        vehicle.start();
    }
}
