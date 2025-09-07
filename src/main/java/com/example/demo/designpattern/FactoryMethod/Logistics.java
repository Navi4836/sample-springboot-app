package com.example.demo.designpattern.FactoryMethod;

public abstract class Logistics {

    public Transport prepareTransport() {
        return getTransport();
    }

    protected abstract Transport getTransport();

}