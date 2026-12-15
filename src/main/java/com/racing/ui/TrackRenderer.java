package com.racing.ui;

import com.racing.core.GameConfig;
import com.racing.track.Checkpoint;
import com.racing.track.Track;
import javafx.geometry.Bounds;
import javafx.geometry.Point2D;
import javafx.geometry.VPos;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.shape.StrokeLineCap;
import javafx.scene.shape.StrokeLineJoin;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.TextAlignment;

import java.util.List;

// Member 4 - Commit 5: add TrackRenderer with debug view for checkpoints
/**
 * Draws the track: grass, curbs, road, start/finish line and start boxes.
 * In debug mode it also draws the invisible checkpoints.
 */
public class TrackRenderer {

    public void draw(GraphicsContext gc, Track track, boolean debug) {
        drawGrass(gc);
        drawRoad(gc, track);
        drawFinishLine(gc, track.getFinishLine());
        drawStartBoxes(gc, track.getStartPositions());
        if (debug) {
            drawCheckpoints(gc, track);
        }
    }

    private void drawGrass(GraphicsContext gc) {
        gc.setFill(Color.web("#2d6a4f"));
        gc.fillRect(0, 0, GameConfig.WINDOW_WIDTH, GameConfig.WINDOW_HEIGHT);
        gc.setFill(Color.web("#40916c"));
        for (int y = 0; y < GameConfig.WINDOW_HEIGHT; y += 80) {
            gc.fillRect(0, y, GameConfig.WINDOW_WIDTH, 40);
        }
    }

    private void drawRoad(GraphicsContext gc, Track track) {
        List<Point2D> points = track.getCenterLine();
        int n = points.size();
        double[] xs = new double[n];
        double[] ys = new double[n];
        for (int i = 0; i < n; i++) {
            xs[i] = points.get(i).getX();
            ys[i] = points.get(i).getY();
        }
        double width = track.getRoadWidth();
        gc.setLineJoin(StrokeLineJoin.ROUND);
        gc.setLineCap(StrokeLineCap.ROUND);

        // red and white curbs
        gc.setStroke(Color.WHITE);
        gc.setLineWidth(width + 14);
        gc.strokePolygon(xs, ys, n);
        gc.setStroke(Color.web("#d62828"));
        gc.setLineDashes(20);
        gc.strokePolygon(xs, ys, n);
        gc.setLineDashes();

        // asphalt
        gc.setStroke(Color.web("#495057"));
        gc.setLineWidth(width);
        gc.strokePolygon(xs, ys, n);

        // dashed middle line
        gc.setStroke(Color.rgb(255, 255, 255, 0.6));
        gc.setLineWidth(2);
        gc.setLineDashes(16, 14);
        gc.strokePolygon(xs, ys, n);
        gc.setLineDashes();
    }

    /** Black and white squares. */
    private void drawFinishLine(GraphicsContext gc, Checkpoint finish) {
        Bounds b = finish.getBounds();
        double size = b.getWidth() / 2;
        int rows = (int) (b.getHeight() / size);
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < 2; col++) {
                gc.setFill((row + col) % 2 == 0 ? Color.WHITE : Color.BLACK);
                gc.fillRect(b.getMinX() + col * size, b.getMinY() + row * size, size, size);
            }
        }
    }

    private void drawStartBoxes(GraphicsContext gc, List<Point2D> starts) {
        gc.setStroke(Color.rgb(255, 255, 255, 0.7));
        gc.setLineWidth(2);
        for (Point2D p : starts) {
            gc.strokeLine(p.getX() + 30, p.getY() - 16, p.getX() + 30, p.getY() + 16);
            gc.strokeLine(p.getX() - 30, p.getY() - 16, p.getX() + 30, p.getY() - 16);
            gc.strokeLine(p.getX() - 30, p.getY() + 16, p.getX() + 30, p.getY() + 16);
        }
    }

    /** Debug mode: shows the invisible checkpoints with their numbers. */
    private void drawCheckpoints(GraphicsContext gc, Track track) {
        gc.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        gc.setTextAlign(TextAlignment.CENTER);
        gc.setTextBaseline(VPos.CENTER);
        for (Checkpoint checkpoint : track.getCheckpoints()) {
            Bounds b = checkpoint.getBounds();
            gc.setFill(Color.rgb(255, 214, 10, 0.45));
            gc.fillRect(b.getMinX(), b.getMinY(), b.getWidth(), b.getHeight());
            gc.setStroke(Color.web("#ffd60a"));
            gc.setLineWidth(2);
            gc.strokeRect(b.getMinX(), b.getMinY(), b.getWidth(), b.getHeight());
            gc.setFill(Color.BLACK);
            gc.fillOval(checkpoint.getX() - 11, checkpoint.getY() - 11, 22, 22);
            gc.setFill(Color.web("#ffd60a"));
            gc.fillText(String.valueOf(checkpoint.getIndex() + 1), checkpoint.getX(), checkpoint.getY());
        }
        gc.setTextAlign(TextAlignment.LEFT);
        gc.setTextBaseline(VPos.BASELINE);
    }
}
