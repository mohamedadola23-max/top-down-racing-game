package com.racing.vehicles;

// Member 2 - Commit 4: add SportsCar, Truck and Bike with VehicleType
/**
 * The vehicles a player can choose. Also works as a factory:
 * VehicleType.TRUCK.create(x, y) returns a new Truck.
 * Ratings (1..5) are shown as bars on the selection screen.
 */
public enum VehicleType {

    SPORTS_CAR("Sports Car", 5, 5, 3),
    TRUCK("Truck", 2, 2, 2),
    BIKE("Bike", 3, 3, 5);

    private final String displayName;
    private final int speedRating;
    private final int accelerationRating;
    private final int handlingRating;

    VehicleType(String displayName, int speedRating, int accelerationRating, int handlingRating) {
        this.displayName = displayName;
        this.speedRating = speedRating;
        this.accelerationRating = accelerationRating;
        this.handlingRating = handlingRating;
    }

    public Vehicle create(double x, double y) {
        return switch (this) {
            case SPORTS_CAR -> new SportsCar(x, y);
            case TRUCK -> new Truck(x, y);
            case BIKE -> new Bike(x, y);
        };
    }

    public String getDisplayName() {
        return displayName;
    }

    public int getSpeedRating() {
        return speedRating;
    }

    public int getAccelerationRating() {
        return accelerationRating;
    }

    public int getHandlingRating() {
        return handlingRating;
    }

    /** Shown in the drop-down menus. */
    @Override
    public String toString() {
        return displayName;
    }
}
