# Top-Down Racing Game - Team Plan

Programming II final project: a **two-player** top-down racing game in **Java 17+ and JavaFX 21**.
Two players share one keyboard, race on the same track, pass the checkpoints in order,
avoid obstacles, collect boosts, and the first one to finish the chosen number of laps wins.

Team of 6. Each member owns separate files, so nobody edits someone else's file and there are no merge conflicts.
Every part of the code starts with a comment that names its owner and commit, for example:

```java
// Member 2 - Commit 3: add boosts, oil, obstacle reactions and the update loop
```

---

## 1. How to run the game

**VS Code:** install the "Extension Pack for Java", open this folder, open
`src/main/java/com/racing/Launcher.java` and click **Run** above `main`.

**IntelliJ IDEA / NetBeans:** open `pom.xml` as a project and run `com.racing.Launcher`.

**Terminal with Maven:** `mvn javafx:run`

Run `Launcher`, not `Main` (running `Main` directly gives "JavaFX runtime components are missing").

**Controls**

| | Gas | Brake / reverse | Steer |
|---|---|---|---|
| Player 1 | `W` | `S` | `A` / `D` |
| Player 2 | `UP` | `DOWN` | `LEFT` / `RIGHT` |

`C` shows / hides the invisible checkpoints (debug mode).

---

## 2. Work split

| Member | Area | Files |
|---|---|---|
| **Member 1** | Project setup, base class, game loop, scenes, winner popup | `pom.xml`, `.gitignore`, `PLAN.md`, `core/GameConfig`, `model/GameObject`, `core/GameLoop`, `core/TimeFormatter`, `core/SceneManager`, `core/RaceSetup`, `ui/WinnerPopup` |
| **Member 2** | Vehicles (abstraction, inheritance, encapsulation, bonus steering) | `vehicles/Vehicle`, `vehicles/SportsCar`, `vehicles/Truck`, `vehicles/Bike`, `vehicles/VehicleType`, `ui/VehicleRenderer` |
| **Member 3** | Controls for two players and race rules | `input/InputHandler`, `input/ControlScheme`, `input/PlayerController`, `race/Player`, `race/RaceManager` |
| **Member 4** | Track, checkpoints, collisions | `track/Track`, `track/Checkpoint`, `track/CollisionDetector`, `ui/TrackRenderer` |
| **Member 5** | Track objects (polymorphism, bonus oil) | `track/TrackObject`, `track/Obstacle`, `track/Cone`, `track/Rock`, `track/Barrel`, `track/Boost`, `track/OilSpill`, `ui/TrackObjectRenderer` |
| **Member 6** | User interface: HUD, Scene 1, Scene 2, Main | `ui/HUD`, `ui/PlayerSetupPanel`, `ui/RaceScene`, `ui/VehicleSelectionScene`, `Main`, `Launcher` |

All Java files are under `src/main/java/com/racing/`. Every member makes **exactly 5 commits** (30 in total).

---

## 3. Git rules

- Only edit **your own** files.
- Use the exact commit message from the table.
- Always run `git pull --rebase` before `git push`.
- Push in the order of the table below, so the project compiles after every push.
- Members who are not comfortable with git commands can upload on the GitHub website:
  **Add file > Upload files**, drag the whole `src` folder of the commit, use the exact commit message,
  and choose **Commit directly to the main branch**.

---

## 4. Commit order (who pushes first)

Each member pushes all of their commits in one go, one member after the other.
The member order follows the dependencies, so the project compiles after every single commit:
vehicles first, then track objects (they act on vehicles), then the track (it places the track objects),
then the race rules (they use the track), then the rest of the core and the popup, and the screens last.

| Step | Member | Commit | Commit message |
|---|---|---|---|
| 1 | Member 1 | 1 | `set up Maven JavaFX project and game config` |
| 2 | Member 1 | 2 | `add GameObject base class` |
| 3 | Member 2 | 1 | `add abstract Vehicle class with private stats` |
| 4 | Member 2 | 2 | `add driving physics with heading and steering` |
| 5 | Member 2 | 3 | `add boosts, oil, obstacle reactions and the update loop` |
| 6 | Member 2 | 4 | `add SportsCar, Truck and Bike with VehicleType` |
| 7 | Member 2 | 5 | `add VehicleRenderer to draw and rotate vehicles` |
| 8 | Member 5 | 1 | `add abstract TrackObject base class` |
| 9 | Member 5 | 2 | `add Obstacle and Cone` |
| 10 | Member 5 | 3 | `add Rock and Barrel obstacles` |
| 11 | Member 5 | 4 | `add Boost pad and OilSpill` |
| 12 | Member 5 | 5 | `add TrackObjectRenderer` |
| 13 | Member 4 | 1 | `add Track with road shape and off-track detection` |
| 14 | Member 4 | 2 | `add checkpoints, finish line and start positions` |
| 15 | Member 4 | 3 | `place obstacles, boosts and oil spills on the track` |
| 16 | Member 4 | 4 | `add CollisionDetector` |
| 17 | Member 4 | 5 | `add TrackRenderer with debug view for checkpoints` |
| 18 | Member 3 | 1 | `add InputHandler to track pressed keys` |
| 19 | Member 3 | 2 | `add ControlScheme and PlayerController` |
| 20 | Member 3 | 3 | `add Player with lap counter and checkpoint index` |
| 21 | Member 3 | 4 | `add RaceManager with countdown and vehicle updates` |
| 22 | Member 3 | 5 | `add lap counting with checkpoints and the winner` |
| 23 | Member 1 | 3 | `add GameLoop and TimeFormatter` |
| 24 | Member 1 | 4 | `add SceneManager and RaceSetup` |
| 25 | Member 1 | 5 | `add WinnerPopup with Restart and Back to Menu` |
| 26 | Member 6 | 1 | `add HUD for both players` |
| 27 | Member 6 | 2 | `add PlayerSetupPanel for choosing a vehicle` |
| 28 | Member 6 | 3 | `add RaceScene (Scene 2) with the game loop and winner popup` |
| 29 | Member 6 | 4 | `add VehicleSelectionScene (Scene 1)` |
| 30 | Member 6 | 5 | `add Main entry point and Launcher` |

---

## 5. Requirements and where they are in the code

| Requirement (from the project file) | Where |
|---|---|
| 1. Game setup: vehicle selection, lap choice (1/3/5), Start Race, 3-2-1-GO countdown, no moving during countdown | `VehicleSelectionScene`, `PlayerSetupPanel`, `RaceManager`, `HUD` |
| 2. Closed track with road, grass and start/finish line | `Track`, `TrackRenderer` |
| 2. 5 invisible checkpoints (shown with `C` in debug mode) | `Track`, `Checkpoint`, `TrackRenderer` |
| 2. Lap counts only after all checkpoints in order, then the finish line | `RaceManager.checkLaps()`, `Player` |
| 2. Cannot leave the screen; grass slows the vehicle | `CollisionDetector.keepInsideScreen()`, `Vehicle.getBaseTopSpeed()` |
| 2. Track layout outside the vehicle classes | `Track` stores checkpoints and track objects |
| 3. Two players drive at the same time (W A S D and arrows) | `InputHandler`, `ControlScheme`, `PlayerController` |
| 3. Speed increases gradually | `Vehicle.applyControls()` |
| 4. Name, top speed, acceleration, handling, own collision reaction | `Vehicle`, `SportsCar`, `Truck`, `Bike` (`onCollision`) |
| 5. Obstacles at fixed positions slow vehicles (amount depends on the vehicle) | `Obstacle`, `Cone`, `Rock`, `Barrel`, `Vehicle.onCollision()` |
| 5. Boost pads: temporary speed increase for 2 seconds | `Boost`, `Vehicle.applyBoost()` |
| 5. All track objects handled the same way by the game loop | `RaceManager.updateVehicles()` calls `applyEffect()` |
| 6. Different start positions, lap counter and checkpoint index per player | `Track.getStartPositions()`, `Player` |
| 6. Winner popup with name, total time, Restart and Back to Menu | `WinnerPopup`, `RaceScene` |
| 7. HUD per player: lap, vehicle name, speed, race timer | `HUD` |
| OOP: abstraction | abstract `Vehicle` with abstract `onCollision()` and `getSpecialEffect()`; abstract `TrackObject`, `Obstacle`, `GameObject` |
| OOP: inheritance | `SportsCar` / `Truck` / `Bike` extend `Vehicle`; `Cone` / `Rock` / `Barrel` extend `Obstacle`; `Obstacle` / `Boost` / `OilSpill` extend `TrackObject` |
| OOP: encapsulation | private fields with getters and controlled setters (`setSpeed`, `setAngle`, `setPosition`, `passCheckpoint`, `completeLap`) |
| OOP: polymorphism | `applyEffect(Vehicle)` overridden by every track object; `onCollision()` overridden by every vehicle |
| Logic separate from drawing; vehicles contain no JavaFX nodes | model classes have no drawing code; `VehicleRenderer`, `TrackRenderer`, `TrackObjectRenderer`, `HUD` draw |
| Bonus: heading, cos/sin movement, visual rotation, handling affects turning | `Vehicle.applyControls()`, `Vehicle.moveForward()`, `VehicleRenderer` |
| Bonus: oil spill = no steering for 1 second, keeps sliding | `OilSpill`, `Vehicle.applyOil()` |
