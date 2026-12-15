package com.racing.input;

import javafx.scene.input.KeyCode;

// Member 3 - Commit 2: add ControlScheme and PlayerController
/**
 * The four keys one player uses.
 * Player 1 uses W A S D, player 2 uses the arrow keys.
 */
public class ControlScheme {

    public static final ControlScheme WASD =
            new ControlScheme(KeyCode.W, KeyCode.S, KeyCode.A, KeyCode.D, "W = gas, S = brake, A / D = steer");
    public static final ControlScheme ARROWS =
            new ControlScheme(KeyCode.UP, KeyCode.DOWN, KeyCode.LEFT, KeyCode.RIGHT,
                    "UP = gas, DOWN = brake, LEFT / RIGHT = steer");

    private final KeyCode accelerateKey;
    private final KeyCode brakeKey;
    private final KeyCode leftKey;
    private final KeyCode rightKey;
    private final String description;

    public ControlScheme(KeyCode accelerateKey, KeyCode brakeKey, KeyCode leftKey, KeyCode rightKey,
                         String description) {
        this.accelerateKey = accelerateKey;
        this.brakeKey = brakeKey;
        this.leftKey = leftKey;
        this.rightKey = rightKey;
        this.description = description;
    }

    public KeyCode getAccelerateKey() {
        return accelerateKey;
    }

    public KeyCode getBrakeKey() {
        return brakeKey;
    }

    public KeyCode getLeftKey() {
        return leftKey;
    }

    public KeyCode getRightKey() {
        return rightKey;
    }

    public String getDescription() {
        return description;
    }
}
