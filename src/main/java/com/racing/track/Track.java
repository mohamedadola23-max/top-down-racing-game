package com.racing.track;

import com.racing.core.GameConfig;
import javafx.geometry.Point2D;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Member 4 - Commit 1: add Track with road shape and off-track detection
/**
 * The race track data (no drawing here; TrackRenderer draws it).
 * The road is a closed loop built around a list of center points.
 * Checkpoints, the finish line and all track objects are stored here,
 * NOT inside the vehicle classes.
 */
public class Track {

    /** Center line of the road, in driving order (clockwise). */
    private static final double[][] CENTER_LINE = {
            {150, 170}, {850, 170}, {920, 240}, {920, 610}, {850, 680},
            {650, 680}, {600, 630}, {600, 480}, {540, 430}, {460, 430},
            {400, 480}, {400, 630}, {350, 680}, {150, 680}, {80, 610},
            {80, 240}
    };
    private final double roadWidth = GameConfig.ROAD_WIDTH;
    private final List<Point2D> centerLine = new ArrayList<>();

    public Track() {
        for (double[] point : CENTER_LINE) {
            centerLine.add(new Point2D(point[0], point[1]));
        }
    }

    /** True on the gray road only. The curbs and the grass count as off the track. */
    public boolean isOnTrack(double x, double y) {
        return distanceToCenterLine(x, y) <= roadWidth / 2;
    }

    public double distanceToCenterLine(double x, double y) {
        double best = Double.MAX_VALUE;
        for (int i = 0; i < centerLine.size(); i++) {
            Point2D a = centerLine.get(i);
            Point2D b = centerLine.get((i + 1) % centerLine.size());
            best = Math.min(best, distanceToSegment(x, y, a, b));
        }
        return best;
    }

    /** Shortest distance from a point to the line segment a-b. */
    private static double distanceToSegment(double px, double py, Point2D a, Point2D b) {
        double dx = b.getX() - a.getX();
        double dy = b.getY() - a.getY();
        double lengthSquared = dx * dx + dy * dy;
        double t = ((px - a.getX()) * dx + (py - a.getY()) * dy) / lengthSquared;
        t = Math.max(0, Math.min(1, t));
        return Math.hypot(px - (a.getX() + t * dx), py - (a.getY() + t * dy));
    }

    public List<Point2D> getCenterLine() {
        return Collections.unmodifiableList(centerLine);
    }

    public double getRoadWidth() {
        return roadWidth;
    }

    // Member 4 - Commit 2: add checkpoints, finish line and start positions
    private static final double GATE_THICKNESS = 16;
    private static final double GATE_LENGTH = 100;

    /**
     * 5 invisible checkpoints, in the order they must be crossed.
     * Each one is a thin rectangle across the road (a "gate").
     */
    private final List<Checkpoint> checkpoints = List.of(
            new Checkpoint(0, 920, 430, GATE_LENGTH, GATE_THICKNESS),
            new Checkpoint(1, 750, 680, GATE_THICKNESS, GATE_LENGTH),
            new Checkpoint(2, 500, 430, GATE_THICKNESS, GATE_LENGTH),
            new Checkpoint(3, 250, 680, GATE_THICKNESS, GATE_LENGTH),
            new Checkpoint(4, 80, 430, GATE_LENGTH, GATE_THICKNESS));

    private final Checkpoint finishLine = new Checkpoint(-1, 300, 170, GATE_THICKNESS, GATE_LENGTH);

    /** A different start position for each player, behind the start line. */
    private final List<Point2D> startPositions = List.of(new Point2D(250, 150), new Point2D(250, 191));

    public List<Checkpoint> getCheckpoints() {
        return checkpoints;
    }

    public Checkpoint getFinishLine() {
        return finishLine;
    }

    public List<Point2D> getStartPositions() {
        return startPositions;
    }

    /** Vehicles start facing right (angle 0). */
    public double getStartAngle() {
        return 0;
    }

    // Member 4 - Commit 3: place obstacles, boosts and oil spills on the track
    /** Every object on the road, stored as the base type TrackObject. */
    private final List<TrackObject> trackObjects = createTrackObjects();

    private static List<TrackObject> createTrackObjects() {
        List<TrackObject> objects = new ArrayList<>();

        // speed pads (last number = road direction in radians)
        objects.add(new Boost(600, 170, 0));
        objects.add(new Boost(920, 540, Math.PI / 2));
        objects.add(new Boost(320, 680, Math.PI));

        // obstacles
        objects.add(new Cone(935, 330));
        objects.add(new Cone(585, 580));
        objects.add(new Cone(470, 445));
        objects.add(new Rock(385, 560));
        objects.add(new Rock(115, 645));
        objects.add(new Barrel(760, 190));
        objects.add(new Barrel(615, 505));

        // oil spills (bonus)
        objects.add(new OilSpill(690, 690));
        objects.add(new OilSpill(95, 320));

        return objects;
    }

    public List<TrackObject> getTrackObjects() {
        return Collections.unmodifiableList(trackObjects);
    }
}
