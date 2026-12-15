package com.racing.input;

import com.racing.vehicles.Vehicle;

// Member 3 - Commit 2: add ControlScheme and PlayerController
/**
 * Connects one player's keys to one vehicle.
 * Every frame it reads the keys and tells the vehicle what to do.
 */
public class PlayerController {

    private final InputHandler input;
    private final ControlScheme keys;
    private final Vehicle vehicle;

    public PlayerController(InputHandler input, ControlScheme keys, Vehicle vehicle) {
        this.input = input;
        this.keys = keys;
        this.vehicle = vehicle;
    }

    public void update() {
        vehicle.setAccelerating(input.isPressed(keys.getAccelerateKey()));
        vehicle.setBraking(input.isPressed(keys.getBrakeKey()));
        vehicle.setTurningLeft(input.isPressed(keys.getLeftKey()));
        vehicle.setTurningRight(input.isPressed(keys.getRightKey()));
    }

    /** Used during the countdown and after the race: the vehicle ignores the keys. */
    public void releaseAll() {
        vehicle.releaseControls();
    }
}
