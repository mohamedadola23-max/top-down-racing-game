package com.racing.ui;

import com.racing.vehicles.VehicleType;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;

// Member 6 - Commit 2: add PlayerSetupPanel for choosing a vehicle
/**
 * The part of the selection screen for ONE player:
 * name, a drop-down menu with the vehicles, a picture of the vehicle,
 * its stats (top speed, acceleration, handling) and its special behavior.
 * The selection screen uses two of these, one for each player.
 */
public final class PlayerSetupPanel extends VBox {

    private final int number;
    private final Color color;
    private final TextField nameField = new TextField();
    private final ComboBox<VehicleType> vehicleBox = new ComboBox<>();
    private final Canvas preview = new Canvas(240, 96);
    private final ProgressBar speedBar = new ProgressBar();
    private final ProgressBar accelerationBar = new ProgressBar();
    private final ProgressBar handlingBar = new ProgressBar();
    private final Label speedLevel = new Label();
    private final Label accelerationLevel = new Label();
    private final Label handlingLevel = new Label();
    private final Label specialLabel = new Label();
    private final VehicleRenderer renderer = new VehicleRenderer();

    public PlayerSetupPanel(int number, String colorHex, String controls, VehicleType startType) {
        super(7);
        this.number = number;
        this.color = Color.web(colorHex);

        Label title = label("PLAYER " + number, 26, colorHex);
        title.setStyle(title.getStyle() + "-fx-font-weight: bold;");

        nameField.setPromptText("Player " + number);
        nameField.setText("Player " + number);
        nameField.setMaxWidth(240);

        vehicleBox.getItems().addAll(VehicleType.values());
        vehicleBox.setValue(startType);
        vehicleBox.setPrefWidth(240);
        vehicleBox.setOnAction(e -> updateStats());

        specialLabel.setWrapText(true);
        specialLabel.setMaxWidth(260);
        specialLabel.setMinHeight(36);

        Label controlsLabel = label("Controls: " + controls, 13, "#adb5bd");
        controlsLabel.setWrapText(true);
        controlsLabel.setMaxWidth(280);
        specialLabel.setStyle("-fx-font-size: 13px; -fx-text-fill: #ffd166;");

        getChildren().addAll(title,
                label("Name", 14, "#ced4da"), nameField,
                label("Vehicle", 14, "#ced4da"), vehicleBox,
                preview,
                statRow("Top speed", speedBar, speedLevel),
                statRow("Acceleration", accelerationBar, accelerationLevel),
                statRow("Handling", handlingBar, handlingLevel),
                specialLabel,
                controlsLabel);
        setAlignment(Pos.TOP_CENTER);
        setPadding(new Insets(12, 16, 12, 16));
        setPrefWidth(320);
        setStyle("-fx-background-color: #1b263b; -fx-background-radius: 14;"
                + "-fx-border-color: " + colorHex + "; -fx-border-width: 3; -fx-border-radius: 14;");

        updateStats();
    }

    /** Shows the bars, the special behavior and the picture of the selected vehicle. */
    private void updateStats() {
        VehicleType type = getSelectedType();
        speedBar.setProgress(type.getSpeedRating() / 5.0);
        accelerationBar.setProgress(type.getAccelerationRating() / 5.0);
        handlingBar.setProgress(type.getHandlingRating() / 5.0);
        speedLevel.setText(level(type.getSpeedRating()));
        accelerationLevel.setText(level(type.getAccelerationRating()));
        handlingLevel.setText(level(type.getHandlingRating()));
        specialLabel.setText("Special: " + type.create(0, 0).getSpecialEffect());

        GraphicsContext g = preview.getGraphicsContext2D();
        g.setFill(Color.web("#495057"));
        g.fillRoundRect(0, 0, preview.getWidth(), preview.getHeight(), 16, 16);
        renderer.drawPreview(g, type, color, preview.getWidth() / 2, preview.getHeight() / 2, 2.2);
    }

    private HBox statRow(String text, ProgressBar bar, Label levelLabel) {
        Label name = label(text, 14, "white");
        name.setMinWidth(95);
        bar.setPrefWidth(115);
        bar.setStyle("-fx-accent: " + toHex(color) + ";");
        levelLabel.setStyle("-fx-font-size: 13px; -fx-text-fill: white;");
        levelLabel.setMinWidth(55);
        HBox row = new HBox(8, name, bar, levelLabel);
        row.setAlignment(Pos.CENTER_LEFT);
        return row;
    }

    /** Rating 1..5 as a word, like the vehicle table in the project file. */
    private static String level(int rating) {
        if (rating >= 5) {
            return "High";
        }
        return rating >= 3 ? "Medium" : "Low";
    }

    public String getPlayerName() {
        String name = nameField.getText().trim();
        return name.isEmpty() ? "Player " + number : name;
    }

    public VehicleType getSelectedType() {
        return vehicleBox.getValue();
    }

    private static Label label(String text, int size, String color) {
        Label label = new Label(text);
        label.setStyle("-fx-font-size: " + size + "px; -fx-text-fill: " + color + ";");
        return label;
    }

    private static String toHex(Color c) {
        return String.format("#%02x%02x%02x",
                (int) Math.round(c.getRed() * 255),
                (int) Math.round(c.getGreen() * 255),
                (int) Math.round(c.getBlue() * 255));
    }
}
