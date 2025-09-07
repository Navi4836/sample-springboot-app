package com.example.demo.designpattern.FactoryMethod;

public class Truck implements Transport {

    @Override
    public void deliver() {
        System.out.println("Delivering by Truck via Road");
    }
}
