package ca.ulaval.glo2004.domain;

import java.awt.Point;
import java.awt.Polygon;

public class ZoneInterdite {
    private Polygon forme; // Placeholder for restricted zone shape
    private Point origine;  // Origin point for the restricted zone

    // Constructor
    public ZoneInterdite(Point origine, Polygon forme) {
        this.origine = origine;
        this.forme = forme;
    }

    // Getters and Setters
    public Point getOrigine() {
        return origine;
    }

    public void setOrigine(Point origine) {
        this.origine = origine;
    }

    public Polygon getForme() {
        return forme;
    }

    public void setForme(Polygon forme) {
        this.forme = forme;
    }
}
