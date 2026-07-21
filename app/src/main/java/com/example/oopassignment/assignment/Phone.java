package com.example.oopassignment.assignment;

/**
 * Demonstrates Abstraction: We focus on what a phone does, not how it works internally.
 */
public abstract class Phone {
    private String brand;
    private int batteryLevel;

    public Phone(String brand) {
        this.brand = brand;
        this.batteryLevel = 100;
    }

    // Encapsulation: Getter and Setter
    public String getBrand() {
        return brand;
    }

    public int getBatteryLevel() {
        return batteryLevel;
    }

    protected void setBatteryLevel(int level) {
        if (level >= 0 && level <= 100) {
            this.batteryLevel = level;
        }
    }

    // Abstract method: Every phone has a core function but implementation varies (Polymorphism)
    public abstract String performCoreFunction();

    public String call(String number) {
        return "Calling " + number + " from " + brand + "...";
    }
}
