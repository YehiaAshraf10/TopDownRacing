package com.racing.model;

public abstract class Vehicle {
    
    private String name;
    private double x;
    private double y;
    private double width;
    private double height;

    private double speed;
    private double maxSpeed;
    private double acceleration;
    private double handling;
    private double angle; 
    private int lap;
    private int currentCheckpoint;

   private double boostTimer;
    private double oilTimer;
    private double controlLossTimer;

    public Vehicle(String name, double maxSpeed, double acceleration, double handling) {
        this.name = name;
        this.maxSpeed = maxSpeed;
        this.acceleration = acceleration;
        this.handling = handling;
        this.width = 40;
        this.height = 24;
        this.speed = 0;
        this.angle = 0;
        this.lap = 1;
        this.currentCheckpoint = 0;
    }

    
    public abstract void onCollision();
    public abstract String getSpecialEffect();

   
    public void reduceSpeed(double keepRatio) {
        this.speed = this.speed * keepRatio;
    }

    public void activateBoost(double seconds) {
        this.boostTimer = seconds;
    }

    public void activateOilSlip(double seconds) {
        this.oilTimer = seconds;
    }

    public void triggerControlLoss(double seconds) {
        this.controlLossTimer = seconds;
    }

   
    public void setPosition(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public void setSpeed(double speed) {
        double currentLimit = (boostTimer > 0) ? maxSpeed * 1.4 : maxSpeed;
        double reverseLimit = -maxSpeed * 0.4;
        if (speed > currentLimit) {
            this.speed = currentLimit;
        } else if (speed < reverseLimit) {
            this.speed = reverseLimit;
        } else {
            this.speed = speed;
        }
    }

    public void setAngle(double angle) { this.angle = angle; }
    public void setLap(int lap) { this.lap = lap; }
    public void setCurrentCheckpoint(int index) { this.currentCheckpoint = index; }
    public void setBoostTimer(double t) { this.boostTimer = Math.max(0, t); }
    public void setOilTimer(double t) { this.oilTimer = Math.max(0, t); }
    public void setControlLossTimer(double t) { this.controlLossTimer = Math.max(0, t); }

   
    public String getName() { return name; }
    public double getX() { return x; }
    public double getY() { return y; }
    public double getWidth() { return width; }
    public double getHeight() { return height; }
    public double getSpeed() { return speed; }
    public double getMaxSpeed() { return maxSpeed; }
    public double getAcceleration() { return acceleration; }
    public double getHandling() { return handling; }
    public double getAngle() { return angle; }
    public int getLap() { return lap; }
    public int getCurrentCheckpoint() { return currentCheckpoint; }
    public double getBoostTimer() { return boostTimer; }
    public double getOilTimer() { return oilTimer; }
    public double getControlLossTimer() { return controlLossTimer; }
}