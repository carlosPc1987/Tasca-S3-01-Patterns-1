package nivel3;


import org.example.nivel3.commands.*;
import org.example.nivel3.controller.VehicleInvoker;
import org.example.nivel3.vehicles.Car;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import org.example.nivel3.interfaces.Vehicle;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


class CarTest {

    private static final Logger logger = LoggerFactory.getLogger(CarTest.class);

    @Test
    void carShouldStart() {
        VehicleInvoker invoker = new VehicleInvoker();
        Vehicle car = new Car();
        invoker.setCommand(new StartCommand(car));
        logger.debug("Test: Car should start");
        assertDoesNotThrow(invoker::run);
    }

    @Test
    void carShouldAccelerate() {
        VehicleInvoker invoker = new VehicleInvoker();
        Vehicle car = new Car();
        invoker.setCommand(new AccelerateCommand(car));
        logger.debug("Test: Car should accelerate");
        assertDoesNotThrow(invoker::run);
    }

    @Test
    void carShouldBrake() {
        VehicleInvoker invoker = new VehicleInvoker();
        Vehicle car = new Car();
        invoker.setCommand(new BrakeCommand(car));
        logger.debug("Test: Car should brake");
        assertDoesNotThrow(invoker::run);
    }
}