package com.racing.vehicles;

// Member 2 - Commit 4: add SportsCar, Truck and Bike with VehicleType
/**
 * Top speed: low, acceleration: low, handling: low.
 * Special behavior: obstacles slow it down much less.
 */
public class Truck extends Vehicle {

    public Truck(double x, double y) {
        super("Truck", x, y, 54, 28, 290, 170, 2.3, 360);
    }

    @Override
    public void onCollision(double severity) {
        reduceSpeed(0.15 * severity);
    }

    @Override
    public String getSpecialEffect() {
        return "Obstacles slow it down much less.";
    }

    @Override
    public VehicleType getType() {
        return VehicleType.TRUCK;
    }
}
