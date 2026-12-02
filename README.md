# 🏎️ 2D Top-Down Racing Game

A two-player 2D top-down arcade racing game built with **Java** and **JavaFX** for the **Programming II** course at **Alexandria National University** (Fall 2026). Two players select unique vehicles and race head-to-head around a closed circuit, navigating checkpoints, dodging hazards, and hitting speed boosts to complete the target number of laps first.

---

## 🎮 Key Features

* **Simultaneous Two-Player Racing:** Both players drive at the same time on a shared track using independent keyboard controls.
* **Vehicle Selection Menu:** Choose between three vehicles, inspect their top speed, acceleration, and handling stats, and select the race length (`1`, `3`, or `5` laps).
* **Pre-Race Countdown & Live HUD:** Includes a `3-2-1-GO` movement-locked countdown, real-time lap tracking, live speed indicators, and a race timer.
* **Ordered Checkpoint Anti-Cheat:** Tracks 4 sequential checkpoints around the circuit so laps only count when completed in order.
* **Track Boundaries & Off-Road Physics:** Clamps vehicles inside the arena and slows them down when driving off-road on grass.
* **Bonus Mechanics Implemented:**
  * **Angle-Based Steering & Rotation:** Vehicles rotate smoothly based on their handling stat and move along their facing angle using `cos` and `sin`.
  * **Oil Spills:** Driving over an oil spill locks steering for `1.0` second, causing the vehicle to slide in its current direction.
* **Post-Race Summary:** Displays the winner and total race time with **Restart** and **Back to Menu** options.

---

## 🚘 Vehicles

Each vehicle inherits from the abstract `Vehicle` class and implements its own stats and collision behavior:

| Vehicle | Top Speed | Acceleration | Handling | Special Collision Behavior |
| :--- | :---: | :---: | :---: | :--- |
| **Sports Car** | High | High | Medium | Loses steering control briefly after hitting an obstacle |
| **Truck** | Low | Low | Low | Heavy frame; obstacles slow it down much less |
| **Bike** | Medium | Medium | High | Sharpest turning, but hitting an obstacle costs more speed |

---

## 🛣️ Track Objects

All interactive items on the track extend `TrackObject` and apply their effects polymorphically:

* **Obstacles:** Fixed hazards placed around the circuit that reduce vehicle speed according to the vehicle's type upon impact.
* **Boosts:** Speed pads that grant a temporary `2.0`-second speed boost before returning the vehicle to normal speed.
* **Oil Spills (Bonus):** Slick patches that disable steering control for `1.0` second while the vehicle continues sliding forward.

---

## 🕹️ Controls

| Action | Player 1 | Player 2 |
| :--- | :---: | :---: |
| **Accelerate** | `W` | `Up Arrow` |
| **Brake / Reverse** | `S` | `Down Arrow` |
| **Steer Left** | `A` | `Left Arrow` |
| **Steer Right** | `D` | `Right Arrow` |

---

## 🧱 Object-Oriented Design & Architecture

The project separates core game logic from JavaFX rendering using a clean package structure:

* **Abstraction:** `Vehicle` and `TrackObject` are `abstract` base classes defining contracts such as `onCollision()`, `getSpecialEffect()`, and `applyEffect(Vehicle v)`.
* **Inheritance:** `SportsCar`, `Truck`, and `Bike` extend `Vehicle`; `Obstacle`, `Boost`, and `OilSpill` extend `TrackObject`.
* **Encapsulation:** Vehicle positions, speeds, angles, lap counts, checkpoint indices, and effect timers are kept `private` with getters and range-clamped setters.
* **Polymorphism:** The race loop processes every item in `List<TrackObject>` via `obj.applyEffect(vehicle)` without checking concrete types.
* **Separation of Concerns:** The `com.racing.model` package contains zero JavaFX dependencies, keeping physics, collision detection (`HitBox`), track layout (`Track`), and race state (`RaceManager`) independent of the UI.
## 📁 Project Structure

```text
src/main/java/com/racing/
├── model/          # Pure Java game logic (Vehicle, Track, TrackObject, HitBox, RaceManager)
├── view/           # JavaFX scenes, track shapes, vehicle visuals, and HUD
└── controller/     # AnimationTimer game loop and simultaneous keyboard input handling
git clone [https://github.com/YehiaAshraf10/TopDownRacing.git](https://github.com/YehiaAshraf10/TopDownRacing.git)
cd TopDownRacing
mvn clean javafx:run
