package com.racing.track;

import com.racing.model.GameObject;
import com.racing.vehicles.Vehicle;

// Member 5 - Commit 1: add abstract TrackObject base class
/**
 * Base class for everything placed on the road (obstacles, boosts, oil spills).
 * The game loop calls applyEffect() on any object a vehicle touches,
 * without checking what type it is (polymorphism).
 * All track objects stay on the track after being touched.
 */
public abstract class TrackObject extends GameObject {

    /** The kinds of track objects, used only to choose how to draw them. */
    public enum Kind { CONE, ROCK, BARREL, BOOST, OIL_SPILL }

    /** Road direction in radians (only matters for the arrows of a boost pad). */
    private final double direction;

    protected TrackObject(double x, double y, double width, double height, double direction) {
        super(x, y, width, height);
        this.direction = direction;
    }

    protected TrackObject(double x, double y, double width, double height) {
        this(x, y, width, height, 0);
    }

    /** What happens to a vehicle that touches this object. Every subclass decides. */
    public abstract void applyEffect(Vehicle vehicle);

    public abstract Kind getKind();

    public double getDirection() {
        return direction;
    }
}
