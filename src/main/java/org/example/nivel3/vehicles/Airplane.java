package org.example.nivel3.vehicles;


import org.example.nivel3.interfaces.Vehicle;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Airplane implements Vehicle {

    private static final Logger logger = LoggerFactory.getLogger(Airplane.class);

    @Override
    public void start() {
        logger.info(" Airplane is starting.");

    }

    @Override
    public void accelerate() {
        logger.info(" Airplane accelerating.");

    }

    @Override
    public void brake() {
        logger.info(" Airplane braking.");

    }
}