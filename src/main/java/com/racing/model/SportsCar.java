/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.racing.model;

public class SportsCar extends Vehicle {
    public SportsCar() {
        super("Sports Car", 320, 220, 150);
    }

    @Override
    public void onCollision() {
        reduceSpeed(0.65);      
        triggerControlLoss(0.8); 
    }

    @Override
    public String getSpecialEffect() {
        return "High speed, but loses more control after hitting obstacles.";
    }
}