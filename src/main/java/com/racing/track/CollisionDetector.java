package com.racing.track;

import com.racing.core.GameConfig;
import com.racing.model.GameObject;
import com.racing.vehicles.Vehicle;

// Member 4 - Commit 4: add CollisionDetector
/**
 * Collision helpers. All methods are static, so no object is needed.
 */
public final class CollisionDetector {

    private CollisionDetector() {
    }

    /** True if the two rectangles touch (uses Bounds.intersects). */
    public static boolean intersects(GameObject a, GameObject b) {
        return a.getBounds().intersects(b.getBounds());
    }

    /** Players can never leave the screen: the vehicle stops at the edge and bounces back. */
    public static void keepInsideScreen(Vehicle vehicle) {
        double r = vehicle.getCollisionRadius();
        double minX = r;
        double maxX = GameConfig.WINDOW_WIDTH - r;
        double minY = GameConfig.HUD_HEIGHT + r;
        double maxY = GameConfig.WINDOW_HEIGHT - r;

        double x = Math.max(minX, Math.min(maxX, vehicle.getX()));
        double y = Math.max(minY, Math.min(maxY, vehicle.getY()));
        if (x != vehicle.getX() || y != vehicle.getY()) {
            vehicle.setPosition(x, y);
            vehicle.bounce();
        }
    }

    /** If the two vehicles overlap, pushes them apart; the one that drove into the other slows down. */
    public static void separateVehicles(Vehicle a, Vehicle b) {
        double dx = b.getX() - a.getX();
        double dy = b.getY() - a.getY();
        double distance = Math.hypot(dx, dy);
        double overlap = a.getCollisionRadius() + b.getCollisionRadius() - distance;
        if (overlap <= 0) {
            return;
        }
        if (distance == 0) {
            dx = 1;
            distance = 1;
        }
        double nx = dx / distance;
        double ny = dy / distance;
        a.setPosition(a.getX() - nx * overlap / 2, a.getY() - ny * overlap / 2);
        b.setPosition(b.getX() + nx * overlap / 2, b.getY() + ny * overlap / 2);
        a.bump(b);
        b.bump(a);
    }
}
