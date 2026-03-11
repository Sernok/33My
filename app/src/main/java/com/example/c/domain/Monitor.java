package com.example.c.domain;


public class Monitor extends Peripheral {
    private double screenSize;
    private String resolution;

    public Monitor(int id, String model, double price, String connectionType,
                   double screenSize, String resolution) {
        super(id, model, price, connectionType);
        this.screenSize = screenSize;
        this.resolution = resolution;
    }

    public double getScreenSize() {
        return screenSize;
    }

    public String getResolution() {
        return resolution;
    }
}