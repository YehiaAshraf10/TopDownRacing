/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.racing.model;

public class Truck extends Vehicle {
    public Truck() {
        super("Truck", 210, 130, 100);
    }

    @Override
    public void onCollision() {
        reduceSpeed(0.85); 
    }

    @Override
    public String getSpecialEffect() {
        return "Tough frame: obstacles slow it down much less.";
    }
}
