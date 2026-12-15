package com.racing.ui;

import com.racing.core.GameConfig;
import com.racing.core.RaceSetup;
import com.racing.core.SceneManager;
import com.racing.input.ControlScheme;
import com.racing.vehicles.VehicleType;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

// Member 6 - Commit 4: add VehicleSelectionScene (Scene 1)
/**
 * Scene 1: each player picks a vehicle, the players choose the number of laps,
 * and "Start Race" opens the race scene.
 */
public class VehicleSelectionScene {

    private final SceneManager sceneManager;

    public VehicleSelectionScene(SceneManager sceneManager) {
        this.sceneManager = sceneManager;
    }

    public void show() {
        Label title = new Label("TOP-DOWN RACING");
        title.setStyle("-fx-font-size: 38px; -fx-font-weight: bold; -fx-text-fill: #ffd166;");
        Label subtitle = new Label("Two players, one keyboard. First to finish all laps wins!");
        subtitle.setStyle("-fx-font-size: 17px; -fx-text-fill: white;");

        PlayerSetupPanel player1 = new PlayerSetupPanel(1, GameConfig.PLAYER1_COLOR,
                ControlScheme.WASD.getDescription(), VehicleType.SPORTS_CAR);
        PlayerSetupPanel player2 = new PlayerSetupPanel(2, GameConfig.PLAYER2_COLOR,
                ControlScheme.ARROWS.getDescription(), VehicleType.TRUCK);
        HBox panels = new HBox(40, player1, player2);
        panels.setAlignment(Pos.CENTER);

        Label lapsLabel = new Label("Number of laps:");
        lapsLabel.setStyle("-fx-font-size: 18px; -fx-text-fill: white;");
        ComboBox<Integer> lapsBox = new ComboBox<>();
        for (int laps : GameConfig.LAP_OPTIONS) {
            lapsBox.getItems().add(laps);
        }
        lapsBox.setValue(GameConfig.DEFAULT_LAPS);
        HBox lapsRow = new HBox(12, lapsLabel, lapsBox);
        lapsRow.setAlignment(Pos.CENTER);

        Button startButton = new Button("Start Race");
        startButton.setStyle("-fx-font-size: 22px; -fx-font-weight: bold; -fx-padding: 10 40;"
                + "-fx-background-color: #06d6a0; -fx-background-radius: 12; -fx-cursor: hand;");
        startButton.setOnAction(e -> {
            RaceSetup setup = new RaceSetup(
                    player1.getPlayerName(), player1.getSelectedType(),
                    player2.getPlayerName(), player2.getSelectedType(),
                    lapsBox.getValue());
            new RaceScene(sceneManager, setup, this::show).show();
        });

        VBox root = new VBox(10, title, subtitle, panels, lapsRow, startButton);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(10));
        root.setStyle("-fx-background-color: linear-gradient(to bottom, #1b263b, #0d1b2a);");
        sceneManager.show(root);
    }
}
