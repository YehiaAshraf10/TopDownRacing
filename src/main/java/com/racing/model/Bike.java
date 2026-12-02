/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.racing.model;

public class Bike extends Vehicle {
    public Bike() {
        super("Bike", 270, 185, 210);
    }

    @Override
    public void onCollision() {
        reduceSpeed(0.35); 
    }

    @Override
    public String getSpecialEffect() {
        return "Sharp handling, but hitting obstacles costs more speed.";
    }
}
