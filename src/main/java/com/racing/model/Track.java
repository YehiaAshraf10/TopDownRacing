/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.racing.model;

import java.util.ArrayList;
import java.util.List;

public class Track {
    private final double width = 1000;
    private final double height = 650;

    
    private final HitBox roadOuter;
    private final HitBox innerGrass;
    private final HitBox finishLine;

    
    private final double p1StartX = 390, p1StartY = 90;
    private final double p2StartX = 390, p2StartY = 145;
    private final double startAngle = 0; // Facing right

    private final List<HitBox> checkpoints;
    private final List<TrackObject> trackObjects;

    public Track() {
        this.roadOuter = new HitBox(80, 60, 840, 530);
        this.innerGrass = new HitBox(240, 200, 520, 250);
        this.finishLine = new HitBox(460, 60, 16, 140);

        this.checkpoints = new ArrayList<>();
        
        checkpoints.add(new HitBox(760, 290, 160, 30)); 
        checkpoints.add(new HitBox(500, 450, 30, 140)); 
        checkpoints.add(new HitBox(80, 290, 160, 30));  
        checkpoints.add(new HitBox(300, 60, 30, 140)); 

        this.trackObjects = new ArrayList<>();
        populateObjects();
    }

    private void populateObjects() {
        trackObjects.clear();
      
        trackObjects.add(new Boost(600, 115));

   
        trackObjects.add(new Obstacle(825, 215));
        trackObjects.add(new OilSpill(820, 375));

      
        trackObjects.add(new Boost(620, 505));
        trackObjects.add(new Obstacle(380, 510));

        
        trackObjects.add(new OilSpill(140, 375));
        trackObjects.add(new Obstacle(140, 215));

        
        trackObjects.add(new Boost(260, 115));
    }

 
    public void resetObjects() {
        for (TrackObject obj : trackObjects) {
            obj.setActive(true);
        }
    }

   
    public boolean isOnRoad(Vehicle v) {
        double centerX = v.getX() + v.getWidth() / 2.0;
        double centerY = v.getY() + v.getHeight() / 2.0;
        return roadOuter.containsPoint(centerX, centerY)
            && !innerGrass.containsPoint(centerX, centerY);
    }

    public double getWidth() { return width; }
    public double getHeight() { return height; }
    public HitBox getRoadOuter() { return roadOuter; }
    public HitBox getInnerGrass() { return innerGrass; }
    public HitBox getFinishLine() { return finishLine; }
    public double getP1StartX() { return p1StartX; }
    public double getP1StartY() { return p1StartY; }
    public double getP2StartX() { return p2StartX; }
    public double getP2StartY() { return p2StartY; }
    public double getStartAngle() { return startAngle; }
    public List<HitBox> getCheckpoints() { return checkpoints; }
    public List<TrackObject> getTrackObjects() { return trackObjects; }
}
