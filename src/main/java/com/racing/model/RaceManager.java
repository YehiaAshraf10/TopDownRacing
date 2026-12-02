/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.racing.model;

public class RaceManager {
    public enum RaceState {
        COUNTDOWN, RACING, FINISHED
    }

    private final Vehicle player1;
    private final Vehicle player2;
    private final Track track;
    private final int totalLaps;

    private RaceState state;
    private double countdownTimer;
    private double goDisplayTimer;
    private double raceTime;
    private String winnerName;

    public RaceManager(Vehicle player1, Vehicle player2, int totalLaps) {
        this.player1 = player1;
        this.player2 = player2;
        this.track = new Track();
        this.totalLaps = totalLaps;
        restartRace();
    }

    public void restartRace() {
        track.resetObjects();
        player1.resetForRace(track.getP1StartX(), track.getP1StartY(), track.getStartAngle());
        player2.resetForRace(track.getP2StartX(), track.getP2StartY(), track.getStartAngle());
        this.state = RaceState.COUNTDOWN;
        this.countdownTimer = 3.0;
        this.goDisplayTimer = 0.0;
        this.raceTime = 0.0;
        this.winnerName = "";
    }

    public void update(double dt,
                       boolean p1Accel, boolean p1Brake, boolean p1Left, boolean p1Right,
                       boolean p2Accel, boolean p2Brake, boolean p2Left, boolean p2Right) {
      
        dt = Math.min(dt, 0.05);

        if (state == RaceState.FINISHED) {
            return;
        }

        
        if (state == RaceState.COUNTDOWN) {
            countdownTimer -= dt;
            if (countdownTimer <= 0) {
                countdownTimer = 0;
                state = RaceState.RACING;
                goDisplayTimer = 0.8; // Show "GO!" briefly as racing starts
            }
            return;
        }

       
        raceTime += dt;
        if (goDisplayTimer > 0) {
            goDisplayTimer = Math.max(0, goDisplayTimer - dt);
        }

        player1.update(dt, p1Accel, p1Brake, p1Left, p1Right);
        player2.update(dt, p2Accel, p2Brake, p2Left, p2Right);

        handleTrackRules(player1, "Player 1", dt);
        if (state == RaceState.RACING) {
            handleTrackRules(player2, "Player 2", dt);
        }
    }

    private void handleTrackRules(Vehicle v, String playerLabel, double dt) {
        
        double clampedX = Math.max(0, Math.min(v.getX(), track.getWidth() - v.getWidth()));
        double clampedY = Math.max(0, Math.min(v.getY(), track.getHeight() - v.getHeight()));
        v.setPosition(clampedX, clampedY);

       
        if (!track.isOnRoad(v)) {
            double grassCap = v.getMaxSpeed() * 0.45;
            if (v.getSpeed() > grassCap) {
                v.setSpeed(v.getSpeed() - 350.0 * dt);
            } else if (v.getSpeed() < -grassCap) {
                v.setSpeed(v.getSpeed() + 350.0 * dt);
            }
        }

       
        HitBox carBox = v.getHitBox();
        for (TrackObject obj : track.getTrackObjects()) {
            if (obj.isActive() && carBox.intersects(obj.getHitBox())) {
                obj.applyEffect(v);
            }
        }

       
        int nextCp = v.getCurrentCheckpoint();
        if (nextCp < track.getCheckpoints().size()) {
            if (carBox.intersects(track.getCheckpoints().get(nextCp))) {
                v.setCurrentCheckpoint(nextCp + 1);
            }
        } else if (carBox.intersects(track.getFinishLine())) {
           
            if (v.getLap() >= totalLaps) {
                state = RaceState.FINISHED;
                winnerName = playerLabel + " (" + v.getName() + ")";
            } else {
                v.setLap(v.getLap() + 1);
                v.setCurrentCheckpoint(0);
            }
        }
    }

    
    public String getCountdownText() {
        if (state == RaceState.COUNTDOWN) {
            return String.valueOf((int) Math.ceil(countdownTimer));
        }
        if (state == RaceState.RACING && goDisplayTimer > 0) {
            return "GO!";
        }
        return "";
    }

    public Vehicle getPlayer1() { return player1; }
    public Vehicle getPlayer2() { return player2; }
    public Track getTrack() { return track; }
    public int getTotalLaps() { return totalLaps; }
    public RaceState getState() { return state; }
    public double getRaceTime() { return raceTime; }
    public String getWinnerName() { return winnerName; }
}