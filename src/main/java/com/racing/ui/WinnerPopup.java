package com.racing.ui;

import com.racing.core.TimeFormatter;
import com.racing.race.Player;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

// Member 1 - Commit 5: add WinnerPopup with Restart and Back to Menu
/**
 * The popup shown on top of the race when someone wins:
 * the winner's name, vehicle and total race time,
 * with a Restart button and a Back to Menu button.
 */
public final class WinnerPopup {

    private static final String BUTTON_STYLE =
            "-fx-font-size: 18px; -fx-font-weight: bold; -fx-padding: 10 26;"
                    + "-fx-background-radius: 10; -fx-cursor: hand;";

    private WinnerPopup() {
    }

    public static StackPane create(Player winner, String winnerColor,
                                   Runnable onRestart, Runnable onBackToMenu) {
        Label title = new Label("WINNER!");
        title.setStyle("-fx-font-size: 54px; -fx-font-weight: bold; -fx-text-fill: #ffd166;");

        Label name = new Label(winner.getName() + "  (" + winner.getVehicle().getName() + ")");
        name.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: " + winnerColor + ";");

        Label time = new Label("Total race time: " + TimeFormatter.format(winner.getFinishTime()));
        time.setStyle("-fx-font-size: 20px; -fx-text-fill: white;");

        Button restart = new Button("Restart");
        restart.setStyle(BUTTON_STYLE + "-fx-background-color: #06d6a0;");
        restart.setOnAction(e -> onRestart.run());

        Button menu = new Button("Back to Menu");
        menu.setStyle(BUTTON_STYLE + "-fx-background-color: #ffd166;");
        menu.setOnAction(e -> onBackToMenu.run());

        HBox buttons = new HBox(20, restart, menu);
        buttons.setAlignment(Pos.CENTER);

        VBox card = new VBox(18, title, name, time, buttons);
        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(30, 50, 30, 50));
        card.setMaxSize(560, 320);
        card.setStyle("-fx-background-color: #1b263b; -fx-background-radius: 18;"
                + "-fx-border-color: #ffd166; -fx-border-width: 3; -fx-border-radius: 18;");

        StackPane overlay = new StackPane(card);
        overlay.setStyle("-fx-background-color: rgba(0, 0, 0, 0.55);");
        return overlay;
    }
}
