package org.example.nivel3.vehicles;

import org.example.nivel3.interfaces.Vehicle;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Car implements Vehicle {

    private static final Logger logger = LoggerFactory.getLogger(Car.class);

    @Override
    public void start() {
        logger.info(" Car is starting...");

    }

    @Override
    public void accelerate() {
        logger.info("️ Car is accelerating...");

    }

    @Override
    public void brake() {
        logger.info(" Car is braking...");

    }
}
