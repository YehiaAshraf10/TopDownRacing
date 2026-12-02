/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.racing.model;

public class OilSpill extends TrackObject {
    public OilSpill(double x, double y) {
        super(x, y, 42, 42);
    }

    @Override
    public void applyEffect(Vehicle v) {
        if (!isActive()) return;
        v.activateOilSlip(1.0);
    }
}