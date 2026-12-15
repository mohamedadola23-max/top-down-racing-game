package com.racing.vehicles;

import com.racing.model.GameObject;
import javafx.geometry.BoundingBox;
import javafx.geometry.Bounds;

// Member 2 - Commit 1: add abstract Vehicle class with private stats
/**
 * Base class of every vehicle (abstraction).
 * SportsCar, Truck and Bike extend it (inheritance) and each one reacts
 * to obstacles in its own way (polymorphism).
 * This class has NO JavaFX drawing code; VehicleRenderer draws it.
 */
public abstract class Vehicle extends GameObject {

    private final String name;
    private final double maxSpeed;
    private final double acceleration;
    private final double handling;
    private final double brakePower;

    /**
     * @param length       size along the driving direction
     * @param width        size from side to side
     * @param maxSpeed     top speed in pixels per second
     * @param acceleration how fast the speed grows (pixels per second, per second)
     * @param handling     how fast the vehicle turns (radians per second)
     * @param brakePower   how fast the brake slows it down
     */
    protected Vehicle(String name, double x, double y, double length, double width,
                      double maxSpeed, double acceleration, double handling, double brakePower) {
        super(x, y, length, width);
        if (maxSpeed <= 0 || acceleration <= 0 || handling <= 0 || brakePower <= 0) {
            throw new IllegalArgumentException("Vehicle stats must be positive");
        }
        this.name = name;
        this.maxSpeed = maxSpeed;
        this.acceleration = acceleration;
        this.handling = handling;
        this.brakePower = brakePower;
    }

    public String getName() {
        return name;
    }

    public double getMaxSpeed() {
        return maxSpeed;
    }

    public double getAcceleration() {
        return acceleration;
    }

    public double getHandling() {
        return handling;
    }

    public double getBrakePower() {
        return brakePower;
    }

    // Member 2 - Commit 2: add driving physics with heading and steering
    private static final double FRICTION = 140;
    private static final double OFF_TRACK_FACTOR = 0.4;
    private static final double REVERSE_FACTOR = 0.35;
    private static final double SPEED_LIMIT_FACTOR = 1.6;
    private static final double FULL_STEER_SPEED = 120;
    private static final double MIN_STEER_FACTOR = 0.35;

    /** Heading in radians: 0 = facing right, grows clockwise. */
    private double angle;
    private double speed;
    private boolean accelerating;
    private boolean braking;
    private boolean turningLeft;
    private boolean turningRight;
    private boolean offTrack;

    /**
     * Gas, brake/reverse, friction and steering for one frame.
     * Speed grows gradually (acceleration), it never jumps to the maximum.
     * Higher handling = faster turning. Steering is inverted when reversing.
     */
    protected void applyControls(double dt, double topSpeed, double accel) {
        if (accelerating) {
            setSpeed(speed + accel * dt);
        } else if (braking) {
            setSpeed(speed - brakePower * dt);
        } else {
            setSpeed(moveTowardZero(speed, FRICTION * dt));
        }

        // faster than allowed (grass, boost ended...) -> slow down smoothly
        if (speed > topSpeed) {
            setSpeed(Math.max(topSpeed, speed - brakePower * dt));
        }

        double steerFactor = Math.min(1.0, Math.abs(speed) / FULL_STEER_SPEED);
        if (accelerating || braking) {
            steerFactor = Math.max(steerFactor, MIN_STEER_FACTOR);
        }
        double steer = handling * steerFactor * dt;
        boolean goingBackward = speed < -1 || (speed <= 1 && braking && !accelerating);
        if (goingBackward) {
            steer = -steer;
        }
        if (turningLeft) {
            setAngle(angle - steer);
        }
        if (turningRight) {
            setAngle(angle + steer);
        }
    }

    /** No pedals: friction slowly stops the vehicle. */
    protected void slowDownNaturally(double dt) {
        setSpeed(moveTowardZero(speed, FRICTION * dt));
    }

    /** Moves in the direction the vehicle is facing (cos and sin of the heading). */
    protected void moveForward(double dt) {
        setPosition(getX() + Math.cos(angle) * speed * dt,
                getY() + Math.sin(angle) * speed * dt);
    }

    private static double moveTowardZero(double value, double amount) {
        if (value > 0) {
            return Math.max(0, value - amount);
        }
        return Math.min(0, value + amount);
    }

    /** Top speed right now: only 40% of the maximum on grass. */
    protected double getBaseTopSpeed() {
        return offTrack ? maxSpeed * OFF_TRACK_FACTOR : maxSpeed;
    }

    /** Controlled setter: the speed always stays between the reverse limit and a safe maximum. */
    protected void setSpeed(double newSpeed) {
        double min = -maxSpeed * REVERSE_FACTOR;
        double max = maxSpeed * SPEED_LIMIT_FACTOR;
        speed = Math.max(min, Math.min(max, newSpeed));
    }

    public double getSpeed() {
        return speed;
    }

    public double getAngle() {
        return angle;
    }

    /** Controlled setter: keeps the angle between -PI and PI. */
    public void setAngle(double angle) {
        this.angle = Math.atan2(Math.sin(angle), Math.cos(angle));
    }

    /** Hitting a wall or the screen edge: bounce back a little. */
    public void bounce() {
        setSpeed(-speed * 0.3);
    }

    /**
     * Touching the other player's vehicle. Only the vehicle that drives INTO
     * the other one slows down (to the other one's speed). Driving side by side costs nothing.
     */
    public void bump(Vehicle other) {
        double towardOther = Math.cos(angle) * (other.getX() - getX()) + Math.sin(angle) * (other.getY() - getY());
        if (towardOther > 0 && speed > other.speed) {
            setSpeed(other.speed * 0.9);
        }
    }

    public double getCollisionRadius() {
        return Math.max(getWidth(), getHeight()) * 0.4;
    }

    /** A square box that does not change when the vehicle rotates. */
    @Override
    public Bounds getBounds() {
        double size = Math.max(getWidth(), getHeight()) * 0.7;
        return new BoundingBox(getX() - size / 2, getY() - size / 2, size, size);
    }

    public void setAccelerating(boolean accelerating) {
        this.accelerating = accelerating;
    }

    public void setBraking(boolean braking) {
        this.braking = braking;
    }

    public void setTurningLeft(boolean turningLeft) {
        this.turningLeft = turningLeft;
    }

    public void setTurningRight(boolean turningRight) {
        this.turningRight = turningRight;
    }

    /** Lets go of every key (used during the countdown and after the race). */
    public void releaseControls() {
        accelerating = false;
        braking = false;
        turningLeft = false;
        turningRight = false;
    }

    public boolean isOffTrack() {
        return offTrack;
    }

    public void setOffTrack(boolean offTrack) {
        this.offTrack = offTrack;
    }

    // Member 2 - Commit 3: add boosts, oil, obstacle reactions and the update loop
    private static final double BOOST_SPEED_FACTOR = 1.5;
    private static final double BOOST_ACCEL_FACTOR = 2.0;
    private static final double BOOST_KICK = 0.4;
    private static final double HIT_COOLDOWN = 1.0;
    private static final double HIT_FLASH_TIME = 0.4;
    private static final double OIL_COOLDOWN = 1.5;

    private double boostTimer;
    private double controlLossTimer;
    private double hitCooldown;
    private double oilCooldown;

    /** Moves the vehicle one frame. Called by the race for every vehicle. */
    public void update(double dt) {
        boostTimer = Math.max(0, boostTimer - dt);
        controlLossTimer = Math.max(0, controlLossTimer - dt);
        hitCooldown = Math.max(0, hitCooldown - dt);
        oilCooldown = Math.max(0, oilCooldown - dt);

        double topSpeed = getBaseTopSpeed();
        double accel = acceleration;
        if (isBoosting()) {
            topSpeed *= BOOST_SPEED_FACTOR;
            accel *= BOOST_ACCEL_FACTOR;
        }

        if (isOutOfControl()) {
            // no steering and no pedals: keeps sliding in the same direction
            slowDownNaturally(dt * 0.5);
        } else {
            applyControls(dt, topSpeed, accel);
        }
        moveForward(dt);
    }

    /**
     * Speed pad: an instant push forward, then a higher top speed and
     * acceleration for a few seconds. After that, the speed goes back to normal.
     */
    public void applyBoost(double seconds) {
        if (seconds <= 0) {
            return;
        }
        if (!isBoosting()) {
            setSpeed(Math.max(speed, 0) + maxSpeed * BOOST_KICK);
        }
        boostTimer = Math.max(boostTimer, seconds);
    }

    /**
     * Oil spill: no steering for a few seconds, the vehicle keeps sliding.
     * After that, the vehicle cannot slip again for a short time,
     * so it can always drive away from the oil (it never gets stuck on it).
     */
    public void applyOil(double seconds) {
        if (seconds <= 0 || isOutOfControl() || oilCooldown > 0) {
            return;
        }
        loseControl(seconds);
        oilCooldown = seconds + OIL_COOLDOWN;
    }

    /**
     * Called when the vehicle touches an obstacle. One hit per second at most,
     * then the vehicle reacts in its own way (see onCollision in each subclass).
     * @param severity 0..1, how hard the obstacle is
     */
    public final void hitObstacle(double severity) {
        if (hitCooldown > 0) {
            return;
        }
        hitCooldown = HIT_COOLDOWN;
        onCollision(Math.max(0, Math.min(1, severity)));
    }

    /** Each vehicle type reacts differently to obstacles (polymorphism). */
    public abstract void onCollision(double severity);

    /** A short sentence that describes the vehicle's special behavior. */
    public abstract String getSpecialEffect();

    /** Removes a part of the current speed. 0.3 = loses 30% of its speed. */
    protected void reduceSpeed(double fractionLost) {
        double fraction = Math.max(0, Math.min(1, fractionLost));
        setSpeed(speed * (1 - fraction));
    }

    protected void loseControl(double seconds) {
        if (seconds > 0) {
            controlLossTimer = Math.max(controlLossTimer, seconds);
        }
    }

    public boolean isBoosting() {
        return boostTimer > 0;
    }

    public boolean isOutOfControl() {
        return controlLossTimer > 0;
    }

    /** True for a short moment right after hitting an obstacle (used to show a red flash). */
    public boolean isRecentlyHit() {
        return hitCooldown > HIT_COOLDOWN - HIT_FLASH_TIME;
    }

    // Member 2 - Commit 4: add SportsCar, Truck and Bike with VehicleType
    /** Which kind of vehicle this is (used by the screens and the renderer). */
    public abstract VehicleType getType();
}
