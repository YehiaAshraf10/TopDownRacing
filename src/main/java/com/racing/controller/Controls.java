/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.racing.controller;

import com.racing.model.RaceManager;
import com.racing.view.RaceView;
import java.util.HashSet;
import java.util.Set;
import javafx.animation.AnimationTimer;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;

public class Controls {
    private final RaceManager raceManager;
    private final RaceView raceView;
    private final Set<KeyCode> activeKeys = new HashSet<>();
    private final AnimationTimer gameLoop;
    private long lastFrameNanos = 0;

    public Controls(RaceManager raceManager, RaceView raceView) {
        this.raceManager = raceManager;
        this.raceView = raceView;

        this.gameLoop = new AnimationTimer() {
            @Override
            public void handle(long now) {
                if (lastFrameNanos == 0) {
                    lastFrameNanos = now;
                    return;
                }
              
                double dt = (now - lastFrameNanos) / 1_000_000_000.0;
                lastFrameNanos = now;

                updateGame(dt);
                raceView.render();
            }
        };
    }

    public void attachControls(Scene scene) {
        scene.setOnKeyPressed(e -> {
            KeyCode code = e.getCode();
            if (code == KeyCode.F1) {
                raceView.toggleDebugCheckpoints();
            } else {
                activeKeys.add(code);
            }
            e.consume();
        });

        scene.setOnKeyReleased(e -> {
            activeKeys.remove(e.getCode());
            e.consume();
        });
    }

    private void updateGame(double dt) {
       
        boolean p1Accel = activeKeys.contains(KeyCode.W);
        boolean p1Brake = activeKeys.contains(KeyCode.S);
        boolean p1Left  = activeKeys.contains(KeyCode.A);
        boolean p1Right = activeKeys.contains(KeyCode.D);

      
        boolean p2Accel = activeKeys.contains(KeyCode.UP);
        boolean p2Brake = activeKeys.contains(KeyCode.DOWN);
        boolean p2Left  = activeKeys.contains(KeyCode.LEFT);
        boolean p2Right = activeKeys.contains(KeyCode.RIGHT);

        raceManager.update(
            dt,
            p1Accel, p1Brake, p1Left, p1Right,
            p2Accel, p2Brake, p2Left, p2Right
        );
    }

    public void start() {
        lastFrameNanos = 0;
        activeKeys.clear();
        gameLoop.start();
    }

    public void stop() {
        gameLoop.stop();
        activeKeys.clear();
    }

    public void restart() {
        activeKeys.clear();
        lastFrameNanos = 0;
        raceManager.restartRace();
        raceView.render();
    }
}