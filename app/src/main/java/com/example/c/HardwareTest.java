package com.example.c;

import android.os.Bundle;
import android.util.Log;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

// Импорт всех созданных классов
import com.example.c.domain.Hardware;
import com.example.c.domain.Computer;
import com.example.c.domain.Laptop;
import com.example.c.domain.Desktop;
import com.example.c.domain.Peripheral;
import com.example.c.domain.Printer;
import com.example.c.domain.Monitor;

public class HardwareTest extends AppCompatActivity {

    private static final String TAG = "HardwareTest";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Создание объектов
        Laptop laptop = new Laptop(101, "MacBook Pro", 1999.99,
                "M3 Pro", 18, 14.2, 18);

        Desktop desktop = new Desktop(102, "Alienware Aurora", 2499.99,
                "Intel i9-13900K", 32, "Mid-Tower", true);

        Printer printer = new Printer(201, "HP LaserJet", 299.99,
                "USB", true, "Laser");

        Monitor monitor = new Monitor(202, "Dell UltraSharp", 449.99,
                "HDMI", 27, "3840x2160");

        // Отображение данных
        printHardware(laptop);
        printHardware(desktop);
        printHardware(printer);
        printHardware(monitor);

        // Демонстрация методов
        Log.d(TAG, "=== Демонстрация методов ===");

        // Применение скидки
        Log.d(TAG, "Original laptop price: $" + laptop.getPrice());
        laptop.applyDiscount(10);
        Log.d(TAG, "Laptop price after 10% discount: $" + laptop.getPrice());

        // Увеличение цены
        Log.d(TAG, "Original monitor price: $" + monitor.getPrice());
        monitor.increasePrice(50);
        Log.d(TAG, "Monitor price after $50 increase: $" + monitor.getPrice());

        // Изменение модели
        Log.d(TAG, "Original printer model: " + printer.getModel());
        printer.setModel("HP LaserJet Pro");
        Log.d(TAG, "Updated printer model: " + printer.getModel());
    }

    // Полиморфный метод для отображения любого Hardware
    private static void printHardware(Hardware hw) {
        Log.d(TAG, "=== Hardware Information ===");
        Log.d(TAG, "ID: " + hw.getId());
        Log.d(TAG, "Model: " + hw.getModel());
        Log.d(TAG, "Price: $" + hw.getPrice());

        // Проверка типа и вывод специфичных полей
        if (hw instanceof Computer) {
            Computer comp = (Computer) hw;
            Log.d(TAG, "Processor: " + comp.getProcessor());
            Log.d(TAG, "RAM: " + comp.getRamGB() + " GB");

            if (hw instanceof Laptop) {
                Laptop lap = (Laptop) hw;
                Log.d(TAG, "Screen Size: " + lap.getScreenSize() + "\"");
                Log.d(TAG, "Battery Life: " + lap.getBatteryLife() + " hours");
            } else if (hw instanceof Desktop) {
                Desktop desk = (Desktop) hw;
                Log.d(TAG, "Form Factor: " + desk.getFormFactor());
                Log.d(TAG, "RGB: " + (desk.hasRGB() ? "Yes" : "No"));
            }
        } else if (hw instanceof Peripheral) {
            Peripheral per = (Peripheral) hw;
            Log.d(TAG, "Connection: " + per.getConnectionType());

            if (hw instanceof Printer) {
                Printer pr = (Printer) hw;
                Log.d(TAG, "Color: " + (pr.isColor() ? "Yes" : "No"));
                Log.d(TAG, "Technology: " + pr.getTechnology());
            } else if (hw instanceof Monitor) {
                Monitor mon = (Monitor) hw;
                Log.d(TAG, "Screen Size: " + mon.getScreenSize() + "\"");
                Log.d(TAG, "Resolution: " + mon.getResolution());
            }
        }
    }
}