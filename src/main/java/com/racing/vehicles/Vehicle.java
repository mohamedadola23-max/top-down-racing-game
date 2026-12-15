package com.racing.vehicles;

import com.racing.model.GameObject;
import javafx.geometry.BoundingBox;
import javafx.geometry.Bounds;

// Member 2 - Commit 1: add abstract Vehicle class with private stats
/**
 * Base class of every vehicle (abstraction).
 * SportsCar, Truck and Bike extend it (inheritance) and each one reacts
 * to obstacles in its own way (polymorphism).
 * This class has NO JavaFX drawing code; VehicleRenderer draws it.
 */
public abstract class Vehicle extends GameObject {

    private final String name;
    private final double maxSpeed;
    private final double acceleration;
    private final double handling;
    private final double brakePower;

    /**
     * @param length       size along the driving direction
     * @param width        size from side to side
     * @param maxSpeed     top speed in pixels per second
     * @param acceleration how fast the speed grows (pixels per second, per second)
     * @param handling     how fast the vehicle turns (radians per second)
     * @param brakePower   how fast the brake slows it down
     */
    protected Vehicle(String name, double x, double y, double length, double width,
                      double maxSpeed, double acceleration, double handling, double brakePower) {
        super(x, y, length, width);
        if (maxSpeed <= 0 || acceleration <= 0 || handling <= 0 || brakePower <= 0) {
            throw new IllegalArgumentException("Vehicle stats must be positive");
        }
        this.name = name;
        this.maxSpeed = maxSpeed;
        this.acceleration = acceleration;
        this.handling = handling;
        this.brakePower = brakePower;
    }

    public String getName() {
        return name;
    }

    public double getMaxSpeed() {
        return maxSpeed;
    }

    public double getAcceleration() {
        return acceleration;
    }

    public double getHandling() {
        return handling;
    }

    public double getBrakePower() {
        return brakePower;
    }
}
