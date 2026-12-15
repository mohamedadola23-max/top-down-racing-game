package com.racing.track;

// Member 5 - Commit 3: add Rock and Barrel obstacles
/**
 * An oil barrel: a medium obstacle.
 */
public class Barrel extends Obstacle {

    public Barrel(double x, double y) {
        super(x, y, 24);
    }

    @Override
    public double getSeverity() {
        return 0.8;
    }

    @Override
    public Kind getKind() {
        return Kind.BARREL;
    }
}
