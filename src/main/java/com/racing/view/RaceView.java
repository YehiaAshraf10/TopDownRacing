/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.racing.view;

import com.racing.model.Boost;
import com.racing.model.HitBox;
import com.racing.model.Obstacle;
import com.racing.model.OilSpill;
import com.racing.model.RaceManager;
import com.racing.model.Track;
import com.racing.model.TrackObject;
import com.racing.model.Vehicle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class RaceView {
    private final BorderPane root;
    private final RaceManager raceManager;

 
    private final Pane p1Node;
    private final Pane p2Node;

  
    private final Map<TrackObject, Node> objectNodes = new HashMap<>();
    private final List<Rectangle> checkpointDebugNodes = new ArrayList<>();
    private boolean debugCheckpointsVisible = false;

 
    private final Label p1NameLabel = new Label();
    private final Label p1LapLabel = new Label();
    private final Label p1SpeedLabel = new Label();
    private final ProgressBar p1SpeedBar = new ProgressBar(0);
    private final Label p1StatusLabel = new Label();

    private final Label p2NameLabel = new Label();
    private final Label p2LapLabel = new Label();
    private final Label p2SpeedLabel = new Label();
    private final ProgressBar p2SpeedBar = new ProgressBar(0);
    private final Label p2StatusLabel = new Label();

    private final Label timerLabel = new Label("00:00.0");
    private final Label countdownLabel = new Label("3");


    private final VBox winnerOverlay;
    private final Label winnerTitleLabel = new Label();
    private final Label winnerTimeLabel = new Label();

    public RaceView(RaceManager raceManager, Runnable onRestart, Runnable onBackToMenu) {
        this.raceManager = raceManager;
        this.root = new BorderPane();

      
        root.setTop(buildHud());

   
        Track track = raceManager.getTrack();
        Pane trackPane = new Pane();
        trackPane.setPrefSize(track.getWidth(), track.getHeight());
        drawTrackSurface(trackPane, track);
        drawTrackObjects(trackPane, track);
        drawDebugCheckpoints(trackPane, track);

        p1Node = createCarVisual("#ff5e57", "P1");
        p2Node = createCarVisual("#0fbcf9", "P2");
        trackPane.getChildren().addAll(p1Node, p2Node);

   
        countdownLabel.setFont(Font.font("System", FontWeight.EXTRA_BOLD, 84));
        countdownLabel.setTextFill(Color.web("#ffdd59"));
        countdownLabel.setStyle("-fx-effect: dropshadow(gaussian, black, 10, 0.7, 0, 0);");

 
        winnerOverlay = buildWinnerOverlay(onRestart, onBackToMenu);

        StackPane centerStack = new StackPane(trackPane, countdownLabel, winnerOverlay);
        root.setCenter(centerStack);

        render();
    }

    private HBox buildHud() {
        HBox hud = new HBox(20);
        hud.setPadding(new Insets(10, 20, 10, 20));
        hud.setAlignment(Pos.CENTER);
        hud.setStyle("-fx-background-color: #1e272e; -fx-border-color: #485460; -fx-border-width: 0 0 2 0;");

        VBox p1Hud = createPlayerHudBox("P1", "#ff5e57", p1NameLabel, p1LapLabel, p1SpeedLabel, p1SpeedBar, p1StatusLabel);
        VBox p2Hud = createPlayerHudBox("P2", "#0fbcf9", p2NameLabel, p2LapLabel, p2SpeedLabel, p2SpeedBar, p2StatusLabel);

        // Center Timer & Hint
        VBox centerBox = new VBox(2);
        centerBox.setAlignment(Pos.CENTER);
        Label timeHeader = new Label("RACE TIME");
        timeHeader.setFont(Font.font("System", FontWeight.BOLD, 11));
        timeHeader.setTextFill(Color.web("#d2dae2"));

        timerLabel.setFont(Font.font("Monospaced", FontWeight.EXTRA_BOLD, 24));
        timerLabel.setTextFill(Color.web("#ffdd59"));

        Label hintLabel = new Label("Press F1: Checkpoints");
        hintLabel.setFont(Font.font("System", 10));
        hintLabel.setTextFill(Color.web("#808e9b"));

        centerBox.getChildren().addAll(timeHeader, timerLabel, hintLabel);

        Region leftSpacer = new Region();
        Region rightSpacer = new Region();
        HBox.setHgrow(leftSpacer, Priority.ALWAYS);
        HBox.setHgrow(rightSpacer, Priority.ALWAYS);

        hud.getChildren().addAll(p1Hud, leftSpacer, centerBox, rightSpacer, p2Hud);
        return hud;
    }

    private VBox createPlayerHudBox(String tag, String color, Label nameLbl, Label lapLbl,
                                    Label speedLbl, ProgressBar speedBar, Label statusLbl) {
        VBox box = new VBox(4);
        box.setPrefWidth(330);

        nameLbl.setFont(Font.font("System", FontWeight.BOLD, 15));
        nameLbl.setTextFill(Color.web(color));

        lapLbl.setFont(Font.font("System", FontWeight.BOLD, 14));
        lapLbl.setTextFill(Color.WHITE);

        statusLbl.setFont(Font.font("System", FontWeight.BOLD, 12));
        statusLbl.setTextFill(Color.web("#ffdd59"));

        HBox topRow = new HBox(12, nameLbl, lapLbl, statusLbl);
        topRow.setAlignment(Pos.CENTER_LEFT);

        speedBar.setPrefWidth(190);
        speedBar.setStyle("-fx-accent: " + color + ";");

        speedLbl.setFont(Font.font("Monospaced", FontWeight.BOLD, 13));
        speedLbl.setTextFill(Color.web("#d2dae2"));

        HBox bottomRow = new HBox(10, speedBar, speedLbl);
        bottomRow.setAlignment(Pos.CENTER_LEFT);

        box.getChildren().addAll(topRow, bottomRow);
        return box;
    }

    private void drawTrackSurface(Pane pane, Track track) {
    
        Rectangle outerGrass = new Rectangle(0, 0, track.getWidth(), track.getHeight());
        outerGrass.setFill(Color.web("#2ecc71"));

        
        HitBox outer = track.getRoadOuter();
        Rectangle road = new Rectangle(outer.getX(), outer.getY(), outer.getWidth(), outer.getHeight());
        road.setFill(Color.web("#3d3d3d"));
        road.setArcWidth(40);
        road.setArcHeight(40);
        road.setStroke(Color.WHITE);
        road.setStrokeWidth(4);

       
        HitBox inner = track.getInnerGrass();
        Rectangle island = new Rectangle(inner.getX(), inner.getY(), inner.getWidth(), inner.getHeight());
        island.setFill(Color.web("#27ae60"));
        island.setArcWidth(30);
        island.setArcHeight(30);
        island.setStroke(Color.WHITE);
        island.setStrokeWidth(4);

        pane.getChildren().addAll(outerGrass, road, island);

      
        HitBox finish = track.getFinishLine();
        int rows = 14;
        int cols = 2;
        double cellW = finish.getWidth() / cols;
        double cellH = finish.getHeight() / rows;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                Rectangle square = new Rectangle(
                    finish.getX() + c * cellW,
                    finish.getY() + r * cellH,
                    cellW,
                    cellH
                );
                square.setFill(((r + c) % 2 == 0) ? Color.WHITE : Color.BLACK);
                pane.getChildren().add(square);
            }
        }
    }

    private void drawTrackObjects(Pane pane, Track track) {
        for (TrackObject obj : track.getTrackObjects()) {
            Node visual;
            if (obj instanceof Obstacle) {
              
                StackPane cone = new StackPane();
                cone.setLayoutX(obj.getX());
                cone.setLayoutY(obj.getY());
                Rectangle base = new Rectangle(obj.getWidth(), obj.getHeight(), Color.web("#e67e22"));
                base.setArcWidth(8);
                base.setArcHeight(8);
                base.setStroke(Color.WHITE);
                base.setStrokeWidth(2);
                Circle top = new Circle(6, Color.WHITE);
                cone.getChildren().addAll(base, top);
                visual = cone;
            } else if (obj instanceof Boost) {
             
                StackPane pad = new StackPane();
                pad.setLayoutX(obj.getX());
                pad.setLayoutY(obj.getY());
                Rectangle rect = new Rectangle(obj.getWidth(), obj.getHeight(), Color.web("#00d8d6"));
                rect.setArcWidth(8);
                rect.setArcHeight(8);
                rect.setStroke(Color.WHITE);
                rect.setStrokeWidth(2);
                Polygon arrow = new Polygon(8.0, 5.0, 26.0, 12.0, 8.0, 19.0);
                arrow.setFill(Color.WHITE);
                pad.getChildren().addAll(rect, arrow);
                visual = pad;
            } else if (obj instanceof OilSpill) {
               
                Circle puddle = new Circle(
                    obj.getX() + obj.getWidth() / 2.0,
                    obj.getY() + obj.getHeight() / 2.0,
                    obj.getWidth() / 2.0,
                    Color.web("#1e272e")
                );
                puddle.setStroke(Color.web("#808e9b"));
                puddle.setStrokeWidth(2);
                visual = puddle;
            } else {
                visual = new Rectangle(obj.getX(), obj.getY(), obj.getWidth(), obj.getHeight());
            }

            objectNodes.put(obj, visual);
            pane.getChildren().add(visual);
        }
    }

    private void drawDebugCheckpoints(Pane pane, Track track) {
        for (HitBox cp : track.getCheckpoints()) {
            Rectangle rect = new Rectangle(cp.getX(), cp.getY(), cp.getWidth(), cp.getHeight());
            rect.setFill(Color.rgb(255, 221, 89, 0.25));
            rect.setStroke(Color.web("#ffdd59"));
            rect.setStrokeWidth(2);
            rect.getStrokeDashArray().addAll(8.0, 6.0);
            rect.setVisible(false);
            checkpointDebugNodes.add(rect);
            pane.getChildren().add(rect);
        }
    }

    private Pane createCarVisual(String bodyColor, String tag) {
        Pane car = new Pane();
        car.setPrefSize(40, 24);

        
        Rectangle t1 = new Rectangle(5, -2, 9, 4);
        Rectangle t2 = new Rectangle(26, -2, 9, 4);
        Rectangle t3 = new Rectangle(5, 22, 9, 4);
        Rectangle t4 = new Rectangle(26, 22, 9, 4);

        
        Rectangle body = new Rectangle(0, 1, 40, 22);
        body.setFill(Color.web(bodyColor));
        body.setArcWidth(10);
        body.setArcHeight(10);
        body.setStroke(Color.WHITE);
        body.setStrokeWidth(1.5);

       
        Rectangle windshield = new Rectangle(25, 4, 8, 16);
        windshield.setFill(Color.web("#1e272e"));
        windshield.setArcWidth(4);
        windshield.setArcHeight(4);

        Label label = new Label(tag);
        label.setLayoutX(5);
        label.setLayoutY(4);
        label.setFont(Font.font("System", FontWeight.BOLD, 10));
        label.setTextFill(Color.WHITE);

        car.getChildren().addAll(t1, t2, t3, t4, body, windshield, label);
        return car;
    }

    private VBox buildWinnerOverlay(Runnable onRestart, Runnable onBackToMenu) {
        VBox overlay = new VBox(18);
        overlay.setAlignment(Pos.CENTER);
        overlay.setMaxSize(460, 260);
        overlay.setPadding(new Insets(25));
        overlay.setStyle(
            "-fx-background-color: rgba(30, 39, 46, 0.95); " +
            "-fx-border-color: #ffdd59; -fx-border-width: 3; " +
            "-fx-border-radius: 14; -fx-background-radius: 14;"
        );
        overlay.setVisible(false);

        Label trophy = new Label("RACE FINISHED!");
        trophy.setFont(Font.font("System", FontWeight.EXTRA_BOLD, 28));
        trophy.setTextFill(Color.web("#ffdd59"));

        winnerTitleLabel.setFont(Font.font("System", FontWeight.BOLD, 20));
        winnerTitleLabel.setTextFill(Color.WHITE);

        winnerTimeLabel.setFont(Font.font("Monospaced", FontWeight.BOLD, 16));
        winnerTimeLabel.setTextFill(Color.web("#0be881"));

        Button restartBtn = new Button("Restart Race");
        restartBtn.setFocusTraversable(false);
        restartBtn.setStyle(
            "-fx-background-color: #05c46b; -fx-text-fill: white; " +
            "-fx-font-weight: bold; -fx-font-size: 14px; -fx-padding: 10 20; -fx-cursor: hand;"
        );
        restartBtn.setOnAction(e -> onRestart.run());

        Button menuBtn = new Button("Back to Menu");
        menuBtn.setFocusTraversable(false);
        menuBtn.setStyle(
            "-fx-background-color: #3c40c6; -fx-text-fill: white; " +
            "-fx-font-weight: bold; -fx-font-size: 14px; -fx-padding: 10 20; -fx-cursor: hand;"
        );
        menuBtn.setOnAction(e -> onBackToMenu.run());

        HBox buttons = new HBox(16, restartBtn, menuBtn);
        buttons.setAlignment(Pos.CENTER);

        overlay.getChildren().addAll(trophy, winnerTitleLabel, winnerTimeLabel, buttons);
        return overlay;
    }

    public void toggleDebugCheckpoints() {
        debugCheckpointsVisible = !debugCheckpointsVisible;
        for (Rectangle rect : checkpointDebugNodes) {
            rect.setVisible(debugCheckpointsVisible);
        }
    }

    
    public void render() {
        Vehicle p1 = raceManager.getPlayer1();
        Vehicle p2 = raceManager.getPlayer2();

      
        p1Node.setLayoutX(p1.getX());
        p1Node.setLayoutY(p1.getY());
        p1Node.setRotate(p1.getAngle());

        p2Node.setLayoutX(p2.getX());
        p2Node.setLayoutY(p2.getY());
        p2Node.setRotate(p2.getAngle());

        
        for (Map.Entry<TrackObject, Node> entry : objectNodes.entrySet()) {
            entry.getValue().setVisible(entry.getKey().isActive());
        }

       
        int totalLaps = raceManager.getTotalLaps();
        updatePlayerHud(p1, "P1", totalLaps, p1NameLabel, p1LapLabel, p1SpeedLabel, p1SpeedBar, p1StatusLabel);
        updatePlayerHud(p2, "P2", totalLaps, p2NameLabel, p2LapLabel, p2SpeedLabel, p2SpeedBar, p2StatusLabel);

        timerLabel.setText(formatTime(raceManager.getRaceTime()));

       
        String cdText = raceManager.getCountdownText();
        countdownLabel.setText(cdText);
        countdownLabel.setVisible(!cdText.isEmpty());

        
        if (raceManager.getState() == RaceManager.RaceState.FINISHED) {
            winnerTitleLabel.setText("Winner: " + raceManager.getWinnerName());
            winnerTimeLabel.setText("Total Time: " + formatTime(raceManager.getRaceTime()));
            winnerOverlay.setVisible(true);
        } else {
            winnerOverlay.setVisible(false);
        }
    }

    private void updatePlayerHud(Vehicle v, String tag, int totalLaps, Label nameLbl, Label lapLbl,
                                 Label speedLbl, ProgressBar speedBar, Label statusLbl) {
        nameLbl.setText(tag + ": " + v.getName());
        lapLbl.setText("Lap " + v.getLap() + "/" + totalLaps);

        double absSpeed = Math.abs(v.getSpeed());
        speedLbl.setText(String.format("%3.0f km/h", absSpeed));
        speedBar.setProgress(Math.min(1.0, absSpeed / v.getMaxSpeed()));

        if (v.getOilTimer() > 0) {
            statusLbl.setText("[OIL SLIP!]");
        } else if (v.getBoostTimer() > 0) {
            statusLbl.setText("[BOOST!]");
        } else if (v.getControlLossTimer() > 0) {
            statusLbl.setText("[SKIDDING!]");
        } else {
            statusLbl.setText("");
        }
    }

    public static String formatTime(double seconds) {
        int mins = (int) (seconds / 60);
        double rem = seconds % 60;
        return String.format("%02d:%04.1f", mins, rem);
    }

    public Parent getRoot() {
        return root;
    }
}