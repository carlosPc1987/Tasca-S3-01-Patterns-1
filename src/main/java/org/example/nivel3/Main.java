package org.example.nivel3;


import org.example.nivel3.interfaces.Vehicle;


import org.example.nivel3.vehicles.Bicycle;
import org.example.nivel3.vehicles.Car;
import org.example.nivel3.vehicles.Boat;
import org.example.nivel3.vehicles.Airplane;


public class Main {
    public static void main(String[] args) {
        Vehicle car = new Car();
        Vehicle boat = new Boat();
        Vehicle airplane = new Airplane();
        Vehicle Bicycle = new Bicycle();

        car.start();
        car.accelerate();
        car.brake();

        boat.start();
        boat.accelerate();
        boat.brake();

        airplane.start();
        airplane.accelerate();
        airplane.brake();

        Bicycle.start();
        Bicycle.accelerate();
        Bicycle.brake();

    }
}