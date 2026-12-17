/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.racing.view;

import com.racing.model.Bike;
import com.racing.model.SportsCar;
import com.racing.model.Truck;
import com.racing.model.Vehicle;
import java.util.function.Consumer;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class SelectionView {
    private final VBox root;

    public static class RaceConfig {
        public final Vehicle p1Vehicle;
        public final Vehicle p2Vehicle;
        public final int laps;

        public RaceConfig(Vehicle p1Vehicle, Vehicle p2Vehicle, int laps) {
            this.p1Vehicle = p1Vehicle;
            this.p2Vehicle = p2Vehicle;
            this.laps = laps;
        }
    }

    public SelectionView(Consumer<RaceConfig> onStartRace) {
        root = new VBox(22);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(30));
        root.setStyle("-fx-background-color: #1e272e;");

        
        Label title = new Label("TOP-DOWN RACING");
        title.setFont(Font.font("System", FontWeight.EXTRA_BOLD, 36));
        title.setTextFill(Color.web("#ffdd59"));

        Label subtitle = new Label("CRAZY RACE");
        subtitle.setFont(Font.font("System", FontWeight.NORMAL, 16));
        subtitle.setTextFill(Color.web("#d2dae2"));

        
        ComboBox<String> p1Box = new ComboBox<>();
        p1Box.getItems().addAll("Sports Car", "Truck", "Bike");
        p1Box.setValue("Sports Car");

        ComboBox<String> p2Box = new ComboBox<>();
        p2Box.getItems().addAll("Sports Car", "Truck", "Bike");
        p2Box.setValue("Bike");

        VBox p1Card = createPlayerCard("PLAYER 1 (W A S D)", "#ff5e57", p1Box);
        VBox p2Card = createPlayerCard("PLAYER 2 (ARROWS)", "#0fbcf9", p2Box);

        HBox cardsRow = new HBox(30, p1Card, p2Card);
        cardsRow.setAlignment(Pos.CENTER);

       
        Label lapLabel = new Label("Number of Laps:");
        lapLabel.setFont(Font.font("System", FontWeight.BOLD, 16));
        lapLabel.setTextFill(Color.WHITE);

        ComboBox<Integer> lapBox = new ComboBox<>();
        lapBox.getItems().addAll(1, 3, 5);
        lapBox.setValue(3);
        lapBox.setStyle("-fx-font-size: 14px;");

        HBox lapRow = new HBox(12, lapLabel, lapBox);
        lapRow.setAlignment(Pos.CENTER);

       
        Button startBtn = new Button("START RACE");
        startBtn.setFont(Font.font("System", FontWeight.BOLD, 20));
        startBtn.setStyle(
            "-fx-background-color: #05c46b; -fx-text-fill: white; " +
            "-fx-padding: 12 36 12 36; -fx-background-radius: 8; -fx-cursor: hand;"
        );

        startBtn.setOnAction(e -> {
            Vehicle v1 = createVehicle(p1Box.getValue());
            Vehicle v2 = createVehicle(p2Box.getValue());
            int laps = lapBox.getValue();
            onStartRace.accept(new RaceConfig(v1, v2, laps));
        });

        root.getChildren().addAll(title, subtitle, cardsRow, lapRow, startBtn);
    }

    private VBox createPlayerCard(String headerText, String accentColor, ComboBox<String> combo) {
        VBox card = new VBox(12);
        card.setPrefWidth(340);
        card.setPadding(new Insets(20));
        card.setStyle(
            "-fx-background-color: #2f3640; -fx-background-radius: 12; " +
            "-fx-border-color: " + accentColor + "; -fx-border-width: 2; -fx-border-radius: 12;"
        );

        Label header = new Label(headerText);
        header.setFont(Font.font("System", FontWeight.BOLD, 18));
        header.setTextFill(Color.web(accentColor));

        combo.setMaxWidth(Double.MAX_VALUE);
        combo.setStyle("-fx-font-size: 14px;");

       
        ProgressBar speedBar = createStatBar(accentColor);
        ProgressBar accelBar = createStatBar(accentColor);
        ProgressBar handlingBar = createStatBar(accentColor);

        Label specialLabel = new Label();
        specialLabel.setWrapText(true);
        specialLabel.setMinHeight(42);
        specialLabel.setTextFill(Color.web("#d2dae2"));
        specialLabel.setFont(Font.font("System", 13));

        
        Runnable refreshStats = () -> {
            Vehicle sample = createVehicle(combo.getValue());
            speedBar.setProgress(sample.getMaxSpeed() / 350.0);
            accelBar.setProgress(sample.getAcceleration() / 250.0);
            handlingBar.setProgress(sample.getHandling() / 230.0);
            specialLabel.setText("Special: " + sample.getSpecialEffect());
        };
        refreshStats.run();
        combo.setOnAction(e -> refreshStats.run());

        card.getChildren().addAll(
            header,
            combo,
            createStatRow("Top Speed", speedBar),
            createStatRow("Acceleration", accelBar),
            createStatRow("Handling", handlingBar),
            specialLabel
        );
        return card;
    }

    private ProgressBar createStatBar(String color) {
        ProgressBar bar = new ProgressBar(0);
        bar.setPrefWidth(180);
        bar.setStyle("-fx-accent: " + color + ";");
        return bar;
    }

    private HBox createStatRow(String labelText, ProgressBar bar) {
        Label lbl = new Label(labelText);
        lbl.setPrefWidth(100);
        lbl.setTextFill(Color.WHITE);
        lbl.setFont(Font.font("System", FontWeight.BOLD, 13));
        HBox row = new HBox(10, lbl, bar);
        row.setAlignment(Pos.CENTER_LEFT);
        return row;
    }

    private Vehicle createVehicle(String choice) {
        switch (choice) {
            case "Truck": return new Truck();
            case "Bike": return new Bike();
            default: return new SportsCar();
        }
    }

    public Parent getRoot() {
        return root;
    }
}