package com.example.demo.designpattern.FactoryMethod;

public class Ship implements Transport {

    @Override
    public void deliver() {
        System.out.println("Delivering by ship via sea");
    }
}
