package com.racing.race;

import com.racing.vehicles.Vehicle;

// Member 3 - Commit 3: add Player with lap counter and checkpoint index
/**
 * One player in the race: name, vehicle, lap counter and current checkpoint index.
 * All fields are private. They can only change through the methods below,
 * so the lap count can never be changed by mistake (encapsulation).
 */
public class Player {

    private final int number;
    private final String name;
    private final Vehicle vehicle;

    private int lapsCompleted;
    private int checkpointIndex;
    private boolean finished;
    private double finishTime;

    public Player(int number, String name, Vehicle vehicle) {
        this.number = number;
        this.name = name;
        this.vehicle = vehicle;
    }

    /** The player reached the next checkpoint in order. */
    public void passCheckpoint(int checkpointCount) {
        if (checkpointIndex < checkpointCount) {
            checkpointIndex++;
        }
    }

    public boolean hasPassedAllCheckpoints(int checkpointCount) {
        return checkpointIndex >= checkpointCount;
    }

    /** Crossed the finish line after all checkpoints: one more lap. */
    public void completeLap(double raceTime, int totalLaps) {
        if (finished) {
            return;
        }
        lapsCompleted++;
        checkpointIndex = 0;
        if (lapsCompleted >= totalLaps) {
            finished = true;
            finishTime = raceTime;
        }
    }

    /** The lap the player is driving now, e.g. 2 in "Lap 2/3". */
    public int getCurrentLap(int totalLaps) {
        return Math.min(lapsCompleted + 1, totalLaps);
    }

    public int getNumber() {
        return number;
    }

    public String getName() {
        return name;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public int getLapsCompleted() {
        return lapsCompleted;
    }

    public int getCheckpointIndex() {
        return checkpointIndex;
    }

    public boolean isFinished() {
        return finished;
    }

    public double getFinishTime() {
        return finishTime;
    }
}
