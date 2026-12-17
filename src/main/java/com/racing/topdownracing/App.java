package com.racing.topdownracing;

import com.racing.controller.Controls;
import com.racing.model.RaceManager;
import com.racing.view.RaceView;
import com.racing.view.SelectionView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {
    private Stage primaryStage;
    private Controls activeController;

    @Override
    public void start(Stage stage) {
        this.primaryStage = stage;
        primaryStage.setTitle("Top-Down Racing Game");
        primaryStage.setResizable(false);
        showMenuScene();
        primaryStage.show();
    }

    private void showMenuScene() {
        if (activeController != null) {
            activeController.stop();
            activeController = null;
        }

        SelectionView selectionView = new SelectionView(config -> startRaceScene(config));
        Scene menuScene = new Scene(selectionView.getRoot(), 1000, 720);
        primaryStage.setScene(menuScene);
    }

    private void startRaceScene(SelectionView.RaceConfig config) {
        RaceManager raceManager = new RaceManager(
            config.p1Vehicle,
            config.p2Vehicle,
            config.laps
        );

        RaceView raceView = new RaceView(
            raceManager,
            () -> {
                if (activeController != null) {
                    activeController.restart();
                }
            },
            this::showMenuScene
        );

        Scene raceScene = new Scene(raceView.getRoot(), 1000, 720);
        activeController = new Controls(raceManager, raceView);
        activeController.attachControls(raceScene);

        primaryStage.setScene(raceScene);
        raceView.getRoot().requestFocus();
        activeController.start();
    }

    public static void main(String[] args) {
        launch(args);
    }
}