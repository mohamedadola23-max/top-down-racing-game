package com.racing.ui;

import com.racing.core.GameConfig;
import com.racing.core.TimeFormatter;
import com.racing.race.Player;
import com.racing.race.RaceManager;
import com.racing.vehicles.Vehicle;
import javafx.geometry.VPos;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.TextAlignment;

import java.util.List;
import java.util.Locale;

// Member 6 - Commit 1: add HUD for both players
/**
 * Heads-Up Display drawn on top of the race.
 * For each player: name, vehicle name, current lap, speed number and speed bar.
 * In the middle: the race timer. Also the 3-2-1-GO countdown and "P1" / "P2" labels.
 */
public class HUD {

    private static final Font NAME_FONT = Font.font("Arial", FontWeight.BOLD, 15);
    private static final Font INFO_FONT = Font.font("Monospaced", FontWeight.BOLD, 15);
    private static final Font TIMER_FONT = Font.font("Monospaced", FontWeight.BOLD, 22);
    private static final Font LABEL_FONT = Font.font("Arial", FontWeight.BOLD, 12);
    private static final Font BIG_FONT = Font.font("Arial", FontWeight.BOLD, 110);
    private static final double SPEED_TO_KMH = 0.6;
    private static final double BAR_WIDTH = 140;

    public void draw(GraphicsContext gc, RaceManager race) {
        gc.save();
        List<Player> players = race.getPlayers();

        gc.setFill(Color.rgb(0, 0, 0, 0.78));
        gc.fillRect(0, 0, GameConfig.WINDOW_WIDTH, GameConfig.HUD_HEIGHT);

        drawPlayerInfo(gc, players.get(0), race.getTotalLaps(), Color.web(GameConfig.PLAYER1_COLOR), true);
        drawPlayerInfo(gc, players.get(1), race.getTotalLaps(), Color.web(GameConfig.PLAYER2_COLOR), false);
        drawTimer(gc, race.getRaceTime());

        for (Player player : players) {
            drawCarLabel(gc, player);
        }
        drawCountdown(gc, race);
        drawDebugHint(gc);
        gc.restore();
    }

    private void drawPlayerInfo(GraphicsContext gc, Player player, int totalLaps, Color color, boolean left) {
        Vehicle vehicle = player.getVehicle();
        String title = "P" + player.getNumber() + "  " + shorten(player.getName()) + "  -  " + vehicle.getName();
        String lap = "Lap " + player.getCurrentLap(totalLaps) + "/" + totalLaps;
        long kmh = Math.round(Math.abs(vehicle.getSpeed()) * SPEED_TO_KMH);
        String speed = String.format(Locale.US, "%3d km/h", kmh);
        double ratio = Math.min(1.0, Math.abs(vehicle.getSpeed()) / (vehicle.getMaxSpeed() * 1.5));

        gc.setTextBaseline(VPos.CENTER);
        gc.setFont(NAME_FONT);
        gc.setFill(color);

        if (left) {
            gc.setTextAlign(TextAlignment.LEFT);
            gc.fillText(title, 15, 17);
            gc.setFont(INFO_FONT);
            gc.setFill(Color.WHITE);
            gc.fillText(lap, 15, 40);
            gc.fillText(speed, 95, 40);
            drawSpeedBar(gc, 185, 34, ratio, color, vehicle.isBoosting());
        } else {
            double right = GameConfig.WINDOW_WIDTH - 15;
            gc.setTextAlign(TextAlignment.RIGHT);
            gc.fillText(title, right, 17);
            gc.setFont(INFO_FONT);
            gc.setFill(Color.WHITE);
            gc.fillText(lap, right, 40);
            gc.fillText(speed, right - 80, 40);
            drawSpeedBar(gc, right - 170 - BAR_WIDTH, 34, ratio, color, vehicle.isBoosting());
        }
    }

    private void drawSpeedBar(GraphicsContext gc, double x, double y, double ratio, Color color, boolean boosting) {
        gc.setFill(Color.web("#343a40"));
        gc.fillRoundRect(x, y, BAR_WIDTH, 12, 6, 6);
        gc.setFill(boosting ? Color.web("#ffd166") : color);
        gc.fillRoundRect(x, y, BAR_WIDTH * ratio, 12, 6, 6);
        gc.setStroke(Color.rgb(255, 255, 255, 0.6));
        gc.setLineWidth(1);
        gc.strokeRoundRect(x, y, BAR_WIDTH, 12, 6, 6);
    }

    private void drawTimer(GraphicsContext gc, double raceTime) {
        gc.setTextAlign(TextAlignment.CENTER);
        gc.setTextBaseline(VPos.CENTER);
        gc.setFont(TIMER_FONT);
        gc.setFill(Color.web("#ffd166"));
        gc.fillText(TimeFormatter.format(raceTime), GameConfig.WINDOW_WIDTH / 2.0, GameConfig.HUD_HEIGHT / 2);
    }

    /** Small "P1" / "P2" label above each vehicle. */
    private void drawCarLabel(GraphicsContext gc, Player player) {
        Vehicle vehicle = player.getVehicle();
        String color = player.getNumber() == 1 ? GameConfig.PLAYER1_COLOR : GameConfig.PLAYER2_COLOR;
        double x = vehicle.getX();
        double y = vehicle.getY() - 28;
        gc.setFill(Color.rgb(0, 0, 0, 0.6));
        gc.fillRoundRect(x - 13, y - 8, 26, 16, 6, 6);
        gc.setFill(Color.web(color));
        gc.setFont(LABEL_FONT);
        gc.setTextAlign(TextAlignment.CENTER);
        gc.setTextBaseline(VPos.CENTER);
        gc.fillText("P" + player.getNumber(), x, y);
    }

    /** 3 - 2 - 1 - GO! in the middle of the screen. */
    private void drawCountdown(GraphicsContext gc, RaceManager race) {
        String text;
        Color color;
        if (race.isCountingDown()) {
            text = String.valueOf((int) Math.ceil(race.getCountdown()));
            color = Color.web("#ffd166");
        } else if (race.isRunning() && race.getRaceTime() < 1) {
            text = "GO!";
            color = Color.web("#06d6a0");
        } else {
            return;
        }
        double cx = GameConfig.WINDOW_WIDTH / 2.0;
        double cy = GameConfig.WINDOW_HEIGHT / 2.0 + 40;
        gc.setTextAlign(TextAlignment.CENTER);
        gc.setTextBaseline(VPos.CENTER);
        gc.setFont(BIG_FONT);
        gc.setFill(Color.rgb(0, 0, 0, 0.6));
        gc.fillText(text, cx + 5, cy + 5);
        gc.setFill(color);
        gc.fillText(text, cx, cy);
    }

    private void drawDebugHint(GraphicsContext gc) {
        gc.setFont(LABEL_FONT);
        gc.setTextAlign(TextAlignment.LEFT);
        gc.setTextBaseline(VPos.BOTTOM);
        gc.setFill(Color.rgb(255, 255, 255, 0.7));
        gc.fillText("C = show / hide checkpoints", 8, GameConfig.WINDOW_HEIGHT - 4);
    }

    private static String shorten(String name) {
        return name.length() > 12 ? name.substring(0, 12) : name;
    }
}
