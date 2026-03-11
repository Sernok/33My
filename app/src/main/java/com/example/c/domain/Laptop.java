package com.example.c.domain;


public class Laptop extends Computer {
    private double screenSize;
    private int batteryLife;

    public Laptop(int id, String model, double price, String processor, int ramGB,
                  double screenSize, int batteryLife) {
        super(id, model, price, processor, ramGB);
        this.screenSize = screenSize;
        this.batteryLife = batteryLife;
    }

    public double getScreenSize() {
        return screenSize;
    }

    public int getBatteryLife() {
        return batteryLife;
    }
}