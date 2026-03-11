package com.example.c.domain;


public class Computer extends Hardware {
    private String processor;
    private int ramGB;

    public Computer(int id, String model, double price, String processor, int ramGB) {
        super(id, model, price);
        this.processor = processor;
        this.ramGB = ramGB;
    }

    public String getProcessor() {
        return processor;
    }

    public int getRamGB() {
        return ramGB;
    }
}