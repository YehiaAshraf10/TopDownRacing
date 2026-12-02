/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.racing.model;

public class Boost extends TrackObject {
    public Boost(double x, double y) {
        super(x, y, 40, 24);
    }

    @Override
    public void applyEffect(Vehicle v) {
        if (!isActive()) return;
        v.activateBoost(2.0);
    }
}