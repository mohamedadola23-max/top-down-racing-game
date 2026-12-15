package com.racing.track;

// Member 5 - Commit 3: add Rock and Barrel obstacles
/**
 * A big rock: the hardest obstacle.
 */
public class Rock extends Obstacle {

    public Rock(double x, double y) {
        super(x, y, 30);
    }

    @Override
    public double getSeverity() {
        return 1.0;
    }

    @Override
    public Kind getKind() {
        return Kind.ROCK;
    }
}
