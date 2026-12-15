package com.racing.core;

import javafx.animation.AnimationTimer;

import java.util.function.DoubleConsumer;

// Member 1 - Commit 3: add GameLoop and TimeFormatter
/**
 * Runs the game about 60 times per second.
 * Calls onUpdate(dt) to move things, then onRender() to draw them.
 * dt = seconds since the last frame.
 */
public class GameLoop extends AnimationTimer {

    private static final double MAX_DELTA = 0.05;

    private final DoubleConsumer onUpdate;
    private final Runnable onRender;
    private long lastTime = -1;

    public GameLoop(DoubleConsumer onUpdate, Runnable onRender) {
        this.onUpdate = onUpdate;
        this.onRender = onRender;
    }

    @Override
    public void handle(long now) {
        if (lastTime < 0) {
            lastTime = now;
            return;
        }
        double dt = Math.min((now - lastTime) / 1_000_000_000.0, MAX_DELTA);
        lastTime = now;
        onUpdate.accept(dt);
        onRender.run();
    }

    @Override
    public void stop() {
        super.stop();
        lastTime = -1;
    }
}
