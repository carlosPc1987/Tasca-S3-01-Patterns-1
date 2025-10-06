package org.example.nivel3.vehicles;

import org.example.nivel3.interfaces.Vehicle;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Boat implements Vehicle {

    private static final Logger logger = LoggerFactory.getLogger(Boat.class);

    @Override
    public void start() {
        logger.info(" Boat is starting.");

    }

    @Override
    public void accelerate() {
        logger.info(" Boat accelerating.");

    }

    @Override
    public void brake() {
        logger.info(" Boat braking.");

    }
}