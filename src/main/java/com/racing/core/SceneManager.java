package com.racing.core;

import javafx.geometry.Rectangle2D;
import javafx.scene.Group;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.Region;
import javafx.scene.paint.Color;
import javafx.scene.transform.Scale;
import javafx.stage.Screen;
import javafx.stage.Stage;

// Member 1 - Commit 4: add SceneManager and RaceSetup
/**
 * Holds the main window (Stage) and switches between scenes.
 * Every screen is designed for 1000 x 740. If the computer screen is smaller,
 * the screen is scaled down so the whole game is always visible.
 */
public class SceneManager {

    private final Stage stage;
    private final double scale;

    public SceneManager(Stage stage) {
        this.stage = stage;
        this.scale = computeScale();
        stage.setTitle(GameConfig.TITLE);
        stage.setResizable(false);
    }

    private static double computeScale() {
        Rectangle2D screen = Screen.getPrimary().getVisualBounds();
        double scaleX = (screen.getWidth() - 40) / GameConfig.WINDOW_WIDTH;
        double scaleY = (screen.getHeight() - 60) / GameConfig.WINDOW_HEIGHT;
        return Math.min(1.0, Math.min(scaleX, scaleY));
    }

    /** Shows the given content in the window and returns the new Scene. */
    public Scene show(Parent content) {
        if (content instanceof Region region) {
            region.setPrefSize(GameConfig.WINDOW_WIDTH, GameConfig.WINDOW_HEIGHT);
        }
        content.getTransforms().setAll(new Scale(scale, scale, 0, 0));
        Scene scene = new Scene(new Group(content),
                GameConfig.WINDOW_WIDTH * scale, GameConfig.WINDOW_HEIGHT * scale, Color.web("#0d1b2a"));
        stage.setScene(scene);
        stage.sizeToScene();
        stage.centerOnScreen();
        stage.show();
        content.requestFocus();
        return scene;
    }

    public Stage getStage() {
        return stage;
    }
}
