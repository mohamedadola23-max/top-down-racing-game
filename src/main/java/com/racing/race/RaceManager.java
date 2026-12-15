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
}
