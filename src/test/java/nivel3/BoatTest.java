package nivel3;

import org.example.nivel3.commands.*;
import org.example.nivel3.controller.VehicleInvoker;
import org.example.nivel3.vehicles.Boat;
import org.example.nivel3.interfaces.Vehicle;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static org.junit.jupiter.api.Assertions.*;

class BoatTest {

    private static final Logger logger = LoggerFactory.getLogger(BoatTest.class);

    @Test
    void boatShouldStart() {
        VehicleInvoker invoker = new VehicleInvoker();
        Vehicle boat = new Boat();
        invoker.setCommand(new StartCommand(boat));
        logger.info("Test: Boat should start");
        assertDoesNotThrow(invoker::run);
    }

    @Test
    void boatShouldAccelerate() {
        VehicleInvoker invoker = new VehicleInvoker();
        Vehicle boat = new Boat();
        invoker.setCommand(new AccelerateCommand(boat));
        logger.info("Test: Boat should accelerate");
        assertDoesNotThrow(invoker::run);
    }

    @Test
    void boatShouldBrake() {
        VehicleInvoker invoker = new VehicleInvoker();
        Vehicle boat = new Boat();
        invoker.setCommand(new BrakeCommand(boat));
        logger.info("Test: Boat should brake");
        assertDoesNotThrow(invoker::run);
    }
}