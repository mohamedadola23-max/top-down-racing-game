package com.racing.ui;

import com.racing.track.TrackObject;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

// Member 5 - Commit 5: add TrackObjectRenderer
/**
 * Draws obstacles, boosts and oil spills.
 * The drawing is kept OUT of the track object classes (logic separate from JavaFX).
 */
public class TrackObjectRenderer {

    /** @param time seconds since the race scene opened, used for small animations */
    public void draw(GraphicsContext gc, TrackObject object, double time) {
        double x = object.getX();
        double y = object.getY();
        double w = object.getWidth();
        double h = object.getHeight();
        switch (object.getKind()) {
            case CONE -> drawCone(gc, x, y, w);
            case ROCK -> drawRock(gc, x, y, w);
            case BARREL -> drawBarrel(gc, x, y, w);
            case BOOST -> drawBoost(gc, x, y, w, h, object.getDirection(), time);
            case OIL_SPILL -> drawOil(gc, x, y, w, h);
        }
    }

    private void drawCone(GraphicsContext gc, double x, double y, double size) {
        gc.setFill(Color.web("#bc4b00"));
        gc.fillRect(x - size / 2, y - size / 2, size, size);
        gc.setFill(Color.web("#ff7b00"));
        gc.fillOval(x - 7, y - 7, 14, 14);
        gc.setStroke(Color.WHITE);
        gc.setLineWidth(2);
        gc.strokeOval(x - 4.5, y - 4.5, 9, 9);
        gc.setFill(Color.web("#ffb703"));
        gc.fillOval(x - 2, y - 2, 4, 4);
    }

    private void drawRock(GraphicsContext gc, double x, double y, double size) {
        double r = size / 2;
        gc.setFill(Color.web("#6c757d"));
        gc.fillPolygon(
                new double[]{x - r, x - r * 0.4, x + r * 0.5, x + r, x + r * 0.6, x - r * 0.5},
                new double[]{y, y - r, y - r * 0.8, y, y + r, y + r * 0.9}, 6);
        gc.setFill(Color.web("#adb5bd"));
        gc.fillOval(x - r * 0.5, y - r * 0.6, r * 0.7, r * 0.5);
        gc.setStroke(Color.web("#343a40"));
        gc.setLineWidth(1.5);
        gc.strokeLine(x - r * 0.2, y + r * 0.1, x + r * 0.4, y + r * 0.5);
    }

    private void drawBarrel(GraphicsContext gc, double x, double y, double size) {
        double r = size / 2;
        gc.setFill(Color.web("#9d0208"));
        gc.fillOval(x - r, y - r, size, size);
        gc.setStroke(Color.web("#370617"));
        gc.setLineWidth(2);
        gc.strokeOval(x - r, y - r, size, size);
        gc.strokeOval(x - r * 0.6, y - r * 0.6, size * 0.6, size * 0.6);
        gc.setFill(Color.web("#ffba08"));
        gc.fillOval(x - 3, y - 3, 6, 6);
    }

    private void drawBoost(GraphicsContext gc, double x, double y, double w, double h,
                           double direction, double time) {
        gc.save();
        gc.translate(x, y);
        gc.rotate(Math.toDegrees(direction));
        gc.setFill(Color.web("#ffd166"));
        gc.fillRoundRect(-w / 2, -h / 2, w, h, 8, 8);

        // three arrows that light up one after another
        double pulse = (time * 2) % 1.0;
        for (int i = 0; i < 3; i++) {
            double ax = -w / 2 + 8 + i * 14;
            double brightness = (i / 3.0 + pulse) % 1.0;
            gc.setFill(Color.rgb(230, 57, 70, 0.4 + 0.6 * brightness));
            gc.fillPolygon(new double[]{ax, ax + 10, ax}, new double[]{-h / 2 + 5, 0, h / 2 - 5}, 3);
        }
        gc.restore();
    }

    private void drawOil(GraphicsContext gc, double x, double y, double w, double h) {
        gc.setFill(Color.rgb(15, 15, 20, 0.9));
        gc.fillOval(x - w / 2, y - h / 2, w, h);
        gc.fillOval(x - w / 2 + 6, y - h / 2 - 5, w * 0.5, h * 0.6);
        gc.fillOval(x + 4, y + 2, w * 0.4, h * 0.5);
        gc.setFill(Color.rgb(155, 93, 229, 0.45));
        gc.fillOval(x - 9, y - 6, 14, 6);
        gc.setFill(Color.rgb(76, 201, 240, 0.35));
        gc.fillOval(x + 2, y + 1, 10, 5);
    }
}
