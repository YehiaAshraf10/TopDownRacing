/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.racing.model;

public class Obstacle extends TrackObject {
    public Obstacle(double x, double y) {
        super(x, y, 28, 28);
    }

    @Override
    public void applyEffect(Vehicle v) {
        if (!isActive()) return;
        v.onCollision();   
        setActive(false);  
    }
}