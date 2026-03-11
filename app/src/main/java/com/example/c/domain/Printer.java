package com.example.c.domain;


public class Printer extends Peripheral {
    private boolean isColor;
    private String technology;

    public Printer(int id, String model, double price, String connectionType,
                   boolean isColor, String technology) {
        super(id, model, price, connectionType);
        this.isColor = isColor;
        this.technology = technology;
    }

    public boolean isColor() {
        return isColor;
    }

    public String getTechnology() {
        return technology;
    }
}
