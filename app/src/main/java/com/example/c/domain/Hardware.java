package com.example.c.domain;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.c.R;


public class Hardware {
    private int id;
    private String model;
    private double price;

    // Конструктор с параметрами
    public Hardware(int id, String model, double price) {
        this.id = id;
        this.model = model;
        this.price = price;
    }

    // Геттеры
    public int getId() {
        return id;
    }

    public String getModel() {
        return model;
    }

    public double getPrice() {
        return price;
    }

    // Сеттер только для model
    public void setModel(String model) {
        this.model = model;
    }

    // Метод увеличения цены
    public void increasePrice(double increase) {
        if (increase > 0) {
            price += increase;
        }
    }

    // Метод применения скидки
    public void applyDiscount(double percent) {
        if (percent > 0 && percent <= 100) {
            price = price * (1 - percent / 100);
        }
    }
}