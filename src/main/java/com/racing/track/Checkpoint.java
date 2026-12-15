package com.racing.track;

import com.racing.model.GameObject;

// Member 4 - Commit 2: add checkpoints, finish line and start positions
/**
 * An invisible rectangle across the road. Players must cross the checkpoints
 * in order (0, 1, 2 ...). The finish line is also a Checkpoint (index -1).
 * They can be shown on the screen in debug mode.
 */
public class Checkpoint extends GameObject {

    private final int index;

    public Checkpoint(int index, double x, double y, double width, double height) {
        super(x, y, width, height);
        this.index = index;
    }

    public int getIndex() {
        return index;
    }

    public boolean isFinishLine() {
        return index < 0;
    }
}
