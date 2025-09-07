package com.example.demo.oop.polymorphism;

import java.io.IOException;

public class Vehicle {

    protected void call() throws IOException {
    }

    public void start() {
        System.out.println("Starting vehicle...");
    }

    public int start(int i) {
        return 1;
    }
}

class Car extends Vehicle {

    @Override
    protected void call() {
        //call();
    }

    @Override
    public void start() {
        System.out.println("Starting car...");
    }
}

class Bike extends Vehicle {
    @Override
    public void start() {
        System.out.println("Starting bike...");
    }
}

class Main {
    public static void main(String[] args) {
        Vehicle vehicle;

        vehicle = new Car();
        vehicle.start();  // Output: Starting car...

        vehicle = new Bike();
        vehicle.start();  // Output: Starting bike...
    }
}