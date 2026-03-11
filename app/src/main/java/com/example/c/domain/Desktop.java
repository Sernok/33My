package com.example.c.domain;


public class Desktop extends Computer {
    private String formFactor;
    private boolean hasRGB;

    public Desktop(int id, String model, double price, String processor, int ramGB,
                   String formFactor, boolean hasRGB) {
        super(id, model, price, processor, ramGB);
        this.formFactor = formFactor;
        this.hasRGB = hasRGB;
    }

    public String getFormFactor() {
        return formFactor;
    }

    public boolean hasRGB() {
        return hasRGB;
    }
}