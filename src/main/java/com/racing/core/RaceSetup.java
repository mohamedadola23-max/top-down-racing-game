package com.racing.core;

import com.racing.vehicles.VehicleType;

// Member 1 - Commit 4: add SceneManager and RaceSetup
/**
 * The choices made on the vehicle selection screen:
 * both player names, both vehicle types and the number of laps.
 * It is passed to the race scene (and reused when the race is restarted).
 */
public class RaceSetup {

    private final String player1Name;
    private final VehicleType player1Vehicle;
    private final String player2Name;
    private final VehicleType player2Vehicle;
    private final int laps;

    public RaceSetup(String player1Name, VehicleType player1Vehicle,
                     String player2Name, VehicleType player2Vehicle, int laps) {
        if (laps < 1) {
            throw new IllegalArgumentException("A race needs at least 1 lap");
        }
        this.player1Name = player1Name;
        this.player1Vehicle = player1Vehicle;
        this.player2Name = player2Name;
        this.player2Vehicle = player2Vehicle;
        this.laps = laps;
    }

    public String getPlayer1Name() {
        return player1Name;
    }

    public VehicleType getPlayer1Vehicle() {
        return player1Vehicle;
    }

    public String getPlayer2Name() {
        return player2Name;
    }

    public VehicleType getPlayer2Vehicle() {
        return player2Vehicle;
    }

    public int getLaps() {
        return laps;
    }
}
