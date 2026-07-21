package com.example.oopassignment.assignment;

/**
 * Demonstrates Inheritance: BasicPhone IS-A Phone.
 */
public class BasicPhone extends Phone {
    public BasicPhone(String brand) {
        super(brand);
    }

    // Polymorphism: Specific implementation for BasicPhone
    @Override
    public String performCoreFunction() {
        return "Making a long-distance call on " + getBrand() + "...";
    }

    public String playSnake() {
        return "Playing the classic Snake game on " + getBrand() + "!";
    }
}
