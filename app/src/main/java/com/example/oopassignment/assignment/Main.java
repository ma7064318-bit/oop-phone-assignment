package com.example.oopassignment.assignment;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Polymorphism: Using base class reference for child objects
        List<Phone> myPhones = new ArrayList<>();
        myPhones.add(new SmartPhone("Pixel 8"));
        myPhones.add(new BasicPhone("Nokia 3310"));

        for (Phone phone : myPhones) {
            System.out.println("Phone Brand: " + phone.getBrand());
            // This calls the overridden method (Polymorphism)
            System.out.println("Core Function: " + phone.performCoreFunction());
            System.out.println("---");
        }
    }
}
