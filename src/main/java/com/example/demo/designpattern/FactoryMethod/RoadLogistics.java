package com.example.demo.designpattern.FactoryMethod;

public class RoadLogistics extends Logistics {

    @Override
    public Truck getTransport() {
        return new Truck();
    }
}
