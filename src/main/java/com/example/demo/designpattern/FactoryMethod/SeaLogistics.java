package com.example.demo.designpattern.FactoryMethod;

public class SeaLogistics extends Logistics {

    @Override
    public Ship getTransport() {
        return new Ship();
    }
}
