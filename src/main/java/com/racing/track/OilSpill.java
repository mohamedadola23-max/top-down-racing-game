package com.racing.track;

import com.racing.core.GameConfig;
import com.racing.vehicles.Vehicle;

// Member 5 - Commit 4: add Boost pad and OilSpill
/**
 * Bonus: an oil spill. The vehicle loses steering control for about
 * 1 second and keeps sliding in the direction it was going.
 */
public class OilSpill extends TrackObject {

    public OilSpill(double x, double y) {
        super(x, y, 46, 32);
    }

    @Override
    public void applyEffect(Vehicle vehicle) {
        vehicle.applyOil(GameConfig.OIL_DURATION);
    }

    @Override
    public Kind getKind() {
        return Kind.OIL_SPILL;
    }
}
