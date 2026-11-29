package com.racing.model;

import javafx.geometry.BoundingBox;
import javafx.geometry.Bounds;

// Member 1 - Commit 2: add GameObject base class
/**
 * Base class for everything that has a position on the track
 * (vehicles, checkpoints, obstacles, boosts).
 * (x, y) is the CENTER of the object. All fields are private (encapsulation).
 * This class has no drawing code: drawing is done by the renderer classes.
 */
public abstract class GameObject {

    private double x;
    private double y;
    private final double width;
    private final double height;

    protected GameObject(double x, double y, double width, double height) {
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Size must be positive");
        }
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    /** The rectangle this object covers, used for collision detection. */
    public Bounds getBounds() {
        return new BoundingBox(x - width / 2, y - height / 2, width, height);
    }

    public boolean intersects(GameObject other) {
        return getBounds().intersects(other.getBounds());
    }

    public double distanceTo(GameObject other) {
        return Math.hypot(other.x - x, other.y - y);
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    /** Controlled setter: refuses positions that are not real numbers. */
    public void setPosition(double x, double y) {
        if (Double.isNaN(x) || Double.isNaN(y)) {
            throw new IllegalArgumentException("Position must be a number");
        }
        this.x = x;
        this.y = y;
    }
}
