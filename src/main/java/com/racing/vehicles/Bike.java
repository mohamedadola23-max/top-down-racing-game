package com.racing.vehicles;

// Member 2 - Commit 4: add SportsCar, Truck and Bike with VehicleType
/**
 * Top speed: medium, acceleration: medium, handling: high.
 * Special behavior: hitting an obstacle costs much more speed.
 */
public class Bike extends Vehicle {

    public Bike(double x, double y) {
        super("Bike", x, y, 36, 14, 335, 220, 3.4, 450);
    }

    @Override
    public void onCollision(double severity) {
        reduceSpeed(0.75 * severity);
    }

    @Override
    public String getSpecialEffect() {
        return "Hitting an obstacle costs much more speed.";
    }

    @Override
    public VehicleType getType() {
        return VehicleType.BIKE;
    }
}
