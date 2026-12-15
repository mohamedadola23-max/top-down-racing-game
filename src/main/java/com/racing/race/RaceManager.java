package com.racing.race;

import com.racing.core.GameConfig;
import com.racing.track.Checkpoint;
import com.racing.track.CollisionDetector;
import com.racing.track.Track;
import com.racing.track.TrackObject;
import com.racing.vehicles.Vehicle;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Member 3 - Commit 4: add RaceManager with countdown and vehicle updates
/**
 * The race logic (no drawing here): countdown, race timer,
 * moving the vehicles, track effects, collisions, laps and the winner.
 */
public class RaceManager {

    public enum RaceState { COUNTDOWN, RUNNING, FINISHED }

    private final Track track;
    private final List<Player> players;
    private final int totalLaps;
    private RaceState state = RaceState.COUNTDOWN;
    private double countdown = GameConfig.COUNTDOWN_SECONDS;
    private double raceTime;

    public RaceManager(Track track, List<Player> players, int totalLaps) {
        this.track = track;
        this.players = new ArrayList<>(players);
        this.totalLaps = totalLaps;
    }

    /** 3-2-1: nobody can move until it reaches zero. */
    private void updateCountdown(double dt) {
        countdown -= dt;
        if (countdown <= 0) {
            countdown = 0;
            state = RaceState.RUNNING;
        }
    }

    /** Moves every vehicle and applies the grass, the screen edges and the track objects. */
    private void updateVehicles(double dt) {
        for (Player player : players) {
            Vehicle vehicle = player.getVehicle();
            vehicle.setOffTrack(!track.isOnTrack(vehicle.getX(), vehicle.getY()));
            vehicle.update(dt);
            CollisionDetector.keepInsideScreen(vehicle);

            // polymorphism: the same call for every object, no type checks
            for (TrackObject object : track.getTrackObjects()) {
                if (CollisionDetector.intersects(vehicle, object)) {
                    object.applyEffect(vehicle);
                }
            }
        }

        for (int i = 0; i < players.size(); i++) {
            for (int j = i + 1; j < players.size(); j++) {
                CollisionDetector.separateVehicles(players.get(i).getVehicle(), players.get(j).getVehicle());
            }
        }
    }

    public RaceState getState() {
        return state;
    }

    public boolean isCountingDown() {
        return state == RaceState.COUNTDOWN;
    }

    public boolean isRunning() {
        return state == RaceState.RUNNING;
    }

    public boolean isFinished() {
        return state == RaceState.FINISHED;
    }

    public double getCountdown() {
        return countdown;
    }

    public double getRaceTime() {
        return raceTime;
    }

    public int getTotalLaps() {
        return totalLaps;
    }

    public List<Player> getPlayers() {
        return Collections.unmodifiableList(players);
    }

    public Track getTrack() {
        return track;
    }

    // Member 3 - Commit 5: add lap counting with checkpoints and the winner
    private Player winner;

    /** Called every frame by the race scene. */
    public void update(double dt) {
        switch (state) {
            case COUNTDOWN -> updateCountdown(dt);
            case RUNNING -> {
                raceTime += dt;
                updateVehicles(dt);
                checkLaps();
            }
            case FINISHED -> updateVehicles(dt);
        }
    }

    /**
     * A lap only counts if the player crossed ALL checkpoints in order and THEN the finish line.
     * Driving back and forth over the finish line does nothing,
     * because the checkpoint index goes back to 0 after every lap.
     */
    private void checkLaps() {
        List<Checkpoint> checkpoints = track.getCheckpoints();
        for (Player player : players) {
            if (player.isFinished()) {
                continue;
            }
            Vehicle vehicle = player.getVehicle();
            if (!player.hasPassedAllCheckpoints(checkpoints.size())) {
                Checkpoint next = checkpoints.get(player.getCheckpointIndex());
                if (CollisionDetector.intersects(vehicle, next)) {
                    player.passCheckpoint(checkpoints.size());
                }
            } else if (CollisionDetector.intersects(vehicle, track.getFinishLine())) {
                player.completeLap(raceTime, totalLaps);
                if (player.isFinished() && winner == null) {
                    winner = player;
                    state = RaceState.FINISHED;
                }
            }
        }
    }

    /** The first player who finished all laps, or null while the race is running. */
    public Player getWinner() {
        return winner;
    }
}
