package com.racing.ui;

import com.racing.core.GameConfig;
import com.racing.core.GameLoop;
import com.racing.core.RaceSetup;
import com.racing.core.SceneManager;
import com.racing.input.ControlScheme;
import com.racing.input.InputHandler;
import com.racing.input.PlayerController;
import com.racing.race.Player;
import com.racing.race.RaceManager;
import com.racing.track.Track;
import com.racing.track.TrackObject;
import com.racing.vehicles.Vehicle;
import com.racing.vehicles.VehicleType;
import javafx.geometry.Point2D;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;

import java.util.List;

// Member 6 - Commit 3: add RaceScene (Scene 2) with the game loop and winner popup
/**
 * Scene 2: the race. Builds the track and both players, runs the game loop,
 * draws everything on a Canvas, and shows the winner popup at the end.
 * The race rules themselves are in RaceManager; this class only connects and draws.
 */
public class RaceScene {

    private final SceneManager sceneManager;
    private final RaceSetup setup;
    private final Runnable onBackToMenu;

    private final InputHandler input = new InputHandler();
    private final TrackRenderer trackRenderer = new TrackRenderer();
    private final TrackObjectRenderer objectRenderer = new TrackObjectRenderer();
    private final VehicleRenderer vehicleRenderer = new VehicleRenderer();
    private final HUD hud = new HUD();

    private RaceManager race;
    private PlayerController controller1;
    private PlayerController controller2;
    private GameLoop gameLoop;
    private GraphicsContext gc;
    private StackPane root;
    private boolean debugMode;
    private boolean popupShown;
    private double animationTime;

    public RaceScene(SceneManager sceneManager, RaceSetup setup, Runnable onBackToMenu) {
        this.sceneManager = sceneManager;
        this.setup = setup;
        this.onBackToMenu = onBackToMenu;
    }

    public void show() {
        Track track = new Track();
        List<Point2D> starts = track.getStartPositions();
        Player player1 = createPlayer(1, setup.getPlayer1Name(), setup.getPlayer1Vehicle(), starts.get(0), track);
        Player player2 = createPlayer(2, setup.getPlayer2Name(), setup.getPlayer2Vehicle(), starts.get(1), track);
        race = new RaceManager(track, List.of(player1, player2), setup.getLaps());

        controller1 = new PlayerController(input, ControlScheme.WASD, player1.getVehicle());
        controller2 = new PlayerController(input, ControlScheme.ARROWS, player2.getVehicle());

        Canvas canvas = new Canvas(GameConfig.WINDOW_WIDTH, GameConfig.WINDOW_HEIGHT);
        gc = canvas.getGraphicsContext2D();
        root = new StackPane(canvas);

        Scene scene = sceneManager.show(root);
        input.attach(scene);
        scene.addEventHandler(KeyEvent.KEY_PRESSED, e -> {
            if (e.getCode() == KeyCode.C) {
                debugMode = !debugMode;
            }
        });

        gameLoop = new GameLoop(this::update, this::render);
        gameLoop.start();
    }

    private Player createPlayer(int number, String name, VehicleType type, Point2D start, Track track) {
        Vehicle vehicle = type.create(start.getX(), start.getY());
        vehicle.setAngle(track.getStartAngle());
        return new Player(number, name, vehicle);
    }

    private void update(double dt) {
        animationTime += dt;
        if (race.isRunning()) {
            controller1.update();
            controller2.update();
        } else {
            controller1.releaseAll();
            controller2.releaseAll();
        }

        race.update(dt);

        if (race.isFinished() && !popupShown) {
            popupShown = true;
            Player winner = race.getWinner();
            String color = winner.getNumber() == 1 ? GameConfig.PLAYER1_COLOR : GameConfig.PLAYER2_COLOR;
            root.getChildren().add(WinnerPopup.create(winner, color, this::restart, this::backToMenu));
        }
    }

    private void render() {
        trackRenderer.draw(gc, race.getTrack(), debugMode);
        for (TrackObject object : race.getTrack().getTrackObjects()) {
            objectRenderer.draw(gc, object, animationTime);
        }
        for (Player player : race.getPlayers()) {
            String color = player.getNumber() == 1 ? GameConfig.PLAYER1_COLOR : GameConfig.PLAYER2_COLOR;
            vehicleRenderer.draw(gc, player.getVehicle(), Color.web(color));
        }
        hud.draw(gc, race);
    }

    /** Same players, same vehicles, same laps: a new race. */
    private void restart() {
        gameLoop.stop();
        new RaceScene(sceneManager, setup, onBackToMenu).show();
    }

    private void backToMenu() {
        gameLoop.stop();
        onBackToMenu.run();
    }
}
