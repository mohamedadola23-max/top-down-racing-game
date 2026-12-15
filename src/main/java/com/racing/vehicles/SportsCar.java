package com.racing.vehicles;

// Member 2 - Commit 4: add SportsCar, Truck and Bike with VehicleType
/**
 * Top speed: high, acceleration: high, handling: medium.
 * Special behavior: loses control for a moment after hitting an obstacle.
 */
public class SportsCar extends Vehicle {

    public SportsCar(double x, double y) {
        super("Sports Car", x, y, 44, 22, 380, 260, 2.6, 420);
    }

    @Override
    public void onCollision(double severity) {
        reduceSpeed(0.35 * severity);
        loseControl(0.45 * severity);
    }

    @Override
    public String getSpecialEffect() {
        return "Loses control for a moment after hitting an obstacle.";
    }

    @Override
    public VehicleType getType() {
        return VehicleType.SPORTS_CAR;
    }
}
