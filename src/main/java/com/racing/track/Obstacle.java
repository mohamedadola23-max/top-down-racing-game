package com.racing.track;

import com.racing.vehicles.Vehicle;

// Member 5 - Commit 2: add Obstacle and Cone
/**
 * Something on the road that slows vehicles down.
 * The obstacle only says how hard it is (severity);
 * each vehicle type decides how much speed it loses.
 */
public abstract class Obstacle extends TrackObject {

    protected Obstacle(double x, double y, double size) {
        super(x, y, size, size);
    }

    @Override
    public void applyEffect(Vehicle vehicle) {
        vehicle.hitObstacle(getSeverity());
    }

    /** 0..1: how hard this obstacle hits. */
    public abstract double getSeverity();
}
