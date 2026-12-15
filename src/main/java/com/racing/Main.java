package com.racing;

import com.racing.core.SceneManager;
import com.racing.ui.VehicleSelectionScene;
import javafx.application.Application;
import javafx.stage.Stage;

// Member 6 - Commit 5: add Main entry point and Launcher
/**
 * JavaFX application. Opens the vehicle selection screen first.
 */
public class Main extends Application {

    @Override
    public void start(Stage stage) {
        SceneManager sceneManager = new SceneManager(stage);
        new VehicleSelectionScene(sceneManager).show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
