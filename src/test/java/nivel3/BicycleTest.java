package nivel3;


import org.example.nivel3.commands.*;
import org.example.nivel3.controller.VehicleInvoker;
import org.example.nivel3.vehicles.Bicycle;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import org.example.nivel3.interfaces.Vehicle;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


class BicycleTest {
    private static final Logger logger = LoggerFactory.getLogger(BicycleTest.class);

    @Test
    void bicycleShouldStart() {
        VehicleInvoker invoker = new VehicleInvoker();
        Vehicle bicycle = new Bicycle();
        invoker.setCommand(new StartCommand(bicycle));
        logger.debug("Test: Bicycle should start");
        assertDoesNotThrow(invoker::run);
    }

    @Test
    void bicycleShouldAccelerate() {
        VehicleInvoker invoker = new VehicleInvoker();
        Vehicle bicycle = new Bicycle();
        invoker.setCommand(new AccelerateCommand(bicycle));
        logger.debug("Test: Bicycle should accelerate");
        assertDoesNotThrow(invoker::run);
    }

    @Test
    void bicycleShouldBrake() {
        VehicleInvoker invoker = new VehicleInvoker();
        Vehicle bicycle = new Bicycle();
        invoker.setCommand(new BrakeCommand(bicycle));
        logger.debug("Test: Bicycle should brake");
        assertDoesNotThrow(invoker::run);
    }
}
