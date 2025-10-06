package nivel3;


import org.example.nivel3.commands.*;
import org.example.nivel3.controller.VehicleInvoker;
import org.example.nivel3.vehicles.Airplane;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.example.nivel3.interfaces.Vehicle;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


class AirplaneTest {

    private static final Logger logger = LoggerFactory.getLogger(AirplaneTest.class);

    @Test
    void airplaneShouldStart() {
        VehicleInvoker invoker = new VehicleInvoker();
        Vehicle airplane = new Airplane();
        invoker.setCommand(new StartCommand(airplane));
        logger.debug("Test: Airplane should start");
        assertDoesNotThrow(invoker::run);
    }


    @Test
    void airplaneShouldAccelerate() {
        VehicleInvoker invoker = new VehicleInvoker();
        Vehicle airplane = new Airplane();
        invoker.setCommand(new AccelerateCommand(airplane));
        logger.debug("Test: Airplane should accelerate");
        assertDoesNotThrow(invoker::run);
    }

    @Test
    void airplaneShouldBrake() {
        VehicleInvoker invoker = new VehicleInvoker();
        Vehicle airplane = new Airplane();
        invoker.setCommand(new BrakeCommand(airplane));
        logger.debug("Test: Airplane should brake");
        assertDoesNotThrow(invoker::run);
    }
}