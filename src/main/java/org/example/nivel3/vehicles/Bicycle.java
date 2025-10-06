package org.example.nivel3.vehicles;

import org.example.nivel3.interfaces.Vehicle;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Bicycle implements Vehicle {

    private static final Logger logger = LoggerFactory.getLogger(Bicycle.class);

    @Override
    public void start() {
        logger.info(" Bicycle is starting.");

    }

    @Override
    public void accelerate() {
        logger.info(" Bicycle accelerating.");

    }

    @Override
    public void brake() {
        logger.info(" Bicycle braking.");

    }
}
