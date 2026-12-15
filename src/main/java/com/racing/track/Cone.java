package com.racing.track;

// Member 5 - Commit 2: add Obstacle and Cone
/**
 * A small traffic cone: the lightest obstacle.
 */
public class Cone extends Obstacle {

    public Cone(double x, double y) {
        super(x, y, 18);
    }

    @Override
    public double getSeverity() {
        return 0.6;
    }

    @Override
    public Kind getKind() {
        return Kind.CONE;
    }
}
