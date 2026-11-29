package com.racing.core;

// Member 1 - Commit 1: set up Maven JavaFX project and game config
/**
 * All game constants in one place, so every class uses the same values.
 */
public final class GameConfig {

    private GameConfig() {
    }

    public static final String TITLE = "Top-Down Racing Game";
    public static final int WINDOW_WIDTH = 1000;
    public static final int WINDOW_HEIGHT = 740;
    public static final double HUD_HEIGHT = 56;

    public static final double ROAD_WIDTH = 80;
    public static final double COUNTDOWN_SECONDS = 3;

    public static final int[] LAP_OPTIONS = {1, 3, 5};
    public static final int DEFAULT_LAPS = 3;

    public static final double BOOST_DURATION = 2.0;
    public static final double OIL_DURATION = 1.0;

    public static final String PLAYER1_COLOR = "#e63946";
    public static final String PLAYER2_COLOR = "#4361ee";
}
