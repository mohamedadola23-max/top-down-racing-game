package com.racing.ui;

import com.racing.vehicles.Vehicle;
import com.racing.vehicles.VehicleType;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

// Member 2 - Commit 5: add VehicleRenderer to draw and rotate vehicles
/**
 * Draws vehicles on the canvas. The drawing is kept OUT of the Vehicle classes,
 * so the game logic stays separate from JavaFX.
 * Every vehicle is drawn facing right, then rotated to match its heading (bonus).
 */
public class VehicleRenderer {

    /** Draws a vehicle in the race, rotated to its heading. */
    public void draw(GraphicsContext gc, Vehicle vehicle, Color color) {
        gc.save();
        gc.translate(vehicle.getX(), vehicle.getY());
        gc.rotate(Math.toDegrees(vehicle.getAngle()));

        double length = vehicle.getWidth();
        double width = vehicle.getHeight();
        if (vehicle.isBoosting()) {
            drawFlame(gc, length, width);
        }
        drawBody(gc, vehicle.getType(), length, width, color);
        if (vehicle.isRecentlyHit()) {
            // just hit an obstacle: red flash around the vehicle
            double r = Math.max(length, width) * 0.85;
            gc.setFill(Color.rgb(239, 71, 111, 0.35));
            gc.fillOval(-r, -r, r * 2, r * 2);
            gc.setStroke(Color.web("#ef476f"));
            gc.setLineWidth(3);
            gc.strokeOval(-r, -r, r * 2, r * 2);
        }
        if (vehicle.isOutOfControl()) {
            gc.setStroke(Color.rgb(255, 255, 255, 0.7));
            gc.setLineWidth(2);
            gc.setLineDashes(4, 4);
            double r = Math.max(length, width) * 0.7;
            gc.strokeOval(-r, -r, r * 2, r * 2);
            gc.setLineDashes();
        }
        gc.restore();
    }

    /** Draws a bigger vehicle in the selection screen, centered at (cx, cy). */
    public void drawPreview(GraphicsContext gc, VehicleType type, Color color,
                            double cx, double cy, double scale) {
        Vehicle sample = type.create(0, 0);
        gc.save();
        gc.translate(cx, cy);
        gc.scale(scale, scale);
        drawBody(gc, type, sample.getWidth(), sample.getHeight(), color);
        gc.restore();
    }

    private void drawBody(GraphicsContext gc, VehicleType type, double length, double width, Color color) {
        switch (type) {
            case SPORTS_CAR -> drawSportsCar(gc, length, width, color);
            case TRUCK -> drawTruck(gc, length, width, color);
            case BIKE -> drawBike(gc, length, width, color);
        }
    }

    private void drawFlame(GraphicsContext gc, double length, double width) {
        double flame = 12 + Math.random() * 10;
        double back = -length / 2;
        gc.setFill(Color.web("#ff9f1c"));
        gc.fillPolygon(new double[]{back, back - flame, back},
                new double[]{-width / 4, 0, width / 4}, 3);
    }

    private void drawWheels(GraphicsContext gc, double length, double width,
                            double wheelLength, double wheelWidth) {
        gc.setFill(Color.web("#111111"));
        double frontX = length / 2 - wheelLength - 4;
        double rearX = -length / 2 + 4;
        double topY = -width / 2 - wheelWidth / 2;
        double bottomY = width / 2 - wheelWidth / 2;
        gc.fillRoundRect(frontX, topY, wheelLength, wheelWidth, 3, 3);
        gc.fillRoundRect(frontX, bottomY, wheelLength, wheelWidth, 3, 3);
        gc.fillRoundRect(rearX, topY, wheelLength, wheelWidth, 3, 3);
        gc.fillRoundRect(rearX, bottomY, wheelLength, wheelWidth, 3, 3);
    }

    private void drawSportsCar(GraphicsContext gc, double l, double w, Color color) {
        drawWheels(gc, l, w, 10, 5);
        gc.setFill(color);
        gc.fillRoundRect(-l / 2, -w / 2, l, w, 12, 12);
        gc.setFill(Color.WHITE);
        gc.fillRect(-l / 2, -2, l, 4);
        gc.setFill(Color.web("#1d3557"));
        gc.fillRoundRect(l * 0.02, -w / 2 + 3, l * 0.2, w - 6, 4, 4);
        gc.setFill(color.darker());
        gc.fillRect(-l / 2 - 2, -w / 2, 4, w);
        gc.setFill(Color.web("#fff3b0"));
        gc.fillOval(l / 2 - 5, -w / 2 + 2, 4, 4);
        gc.fillOval(l / 2 - 5, w / 2 - 6, 4, 4);
    }

    private void drawTruck(GraphicsContext gc, double l, double w, Color color) {
        drawWheels(gc, l, w, 12, 6);
        gc.setFill(Color.web("#adb5bd"));
        gc.fillRect(-l / 2, -w / 2, l * 0.62, w);
        gc.setStroke(Color.web("#6c757d"));
        gc.setLineWidth(1);
        for (int i = 1; i < 4; i++) {
            double lineX = -l / 2 + i * l * 0.155;
            gc.strokeLine(lineX, -w / 2 + 2, lineX, w / 2 - 2);
        }
        gc.setFill(color);
        gc.fillRoundRect(l * 0.14, -w / 2 + 1, l * 0.36, w - 2, 8, 8);
        gc.setFill(Color.web("#1d3557"));
        gc.fillRect(l * 0.36, -w / 2 + 4, 5, w - 8);
    }

    private void drawBike(GraphicsContext gc, double l, double w, Color color) {
        gc.setFill(Color.web("#111111"));
        gc.fillOval(l / 2 - 12, -3, 12, 6);
        gc.fillOval(-l / 2, -3, 12, 6);
        gc.setFill(color);
        gc.fillRoundRect(-l / 2 + 6, -4, l - 12, 8, 6, 6);
        gc.setStroke(Color.web("#ced4da"));
        gc.setLineWidth(2);
        gc.strokeLine(l / 2 - 12, -w / 2, l / 2 - 12, w / 2);
        gc.setFill(color.darker());
        gc.fillOval(-6, -6, 12, 12);
        gc.setFill(Color.web("#1d3557"));
        gc.fillRect(2, -3, 3, 6);
    }
}
