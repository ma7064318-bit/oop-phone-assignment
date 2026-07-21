package com.example.oopassignment.assignment;

/**
 * Demonstrates Inheritance: SmartPhone IS-A Phone.
 */
public class SmartPhone extends Phone {
    public SmartPhone(String brand) {
        super(brand);
    }

    // Polymorphism: Specific implementation for SmartPhone
    @Override
    public String performCoreFunction() {
        return "Browsing the Web and running Apps on " + getBrand() + "!";
    }

    public String takePhoto() {
        return "Taking a high-res photo with " + getBrand() + "!";
    }
}
