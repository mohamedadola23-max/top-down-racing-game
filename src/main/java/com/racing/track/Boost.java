package com.racing.track;

import com.racing.core.GameConfig;
import com.racing.vehicles.Vehicle;

// Member 5 - Commit 4: add Boost pad and OilSpill
/**
 * A speed pad: the vehicle gets a temporary speed increase (2 seconds).
 * When the time is over, the speed goes back to normal.
 */
public class Boost extends TrackObject {

    public Boost(double x, double y, double direction) {
        super(x, y, 52, 32, direction);
    }

    @Override
    public void applyEffect(Vehicle vehicle) {
        vehicle.applyBoost(GameConfig.BOOST_DURATION);
    }

    @Override
    public Kind getKind() {
        return Kind.BOOST;
    }
}
