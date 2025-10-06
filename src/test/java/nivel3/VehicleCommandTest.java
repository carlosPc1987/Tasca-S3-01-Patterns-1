package nivel3;

import org.example.nivel3.commands.*;
import org.example.nivel3.controller.VehicleInvoker;
import org.example.nivel3.interfaces.Vehicle;
import org.example.nivel3.vehicles.*;
import org.junit.jupiter.api.Test;

class VehicleCommandTest {
    @Test
    void testCommands() {
        VehicleInvoker invoker = new VehicleInvoker();

        Vehicle car = new Car();
        Vehicle boat = new Boat();

        invoker.setCommand(new StartCommand(car));
        invoker.run();

        invoker.setCommand(new AccelerateCommand(boat));
        invoker.run();
    }
}