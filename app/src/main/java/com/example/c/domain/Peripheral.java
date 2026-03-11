package com.example.c.domain;


public class Peripheral extends Hardware {
    private String connectionType;

    public Peripheral(int id, String model, double price, String connectionType) {
        super(id, model, price);
        this.connectionType = connectionType;
    }

    public String getConnectionType() {
        return connectionType;
    }
}