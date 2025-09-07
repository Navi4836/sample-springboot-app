package com.example.demo.designpattern.FactoryMethod;

import java.util.HashMap;
import java.util.Map;

public class Client {

    public static Logistics logistics;

    static Map<String, String> transportMode = new HashMap<>();

    public static void main(String[] args) {
        populateConfigurations();
        Logistics logistics = chooseLogisticsByLocation("London");
        Transport transport = logistics.prepareTransport();
        transport.deliver();
    }

    private static void populateConfigurations() {
        transportMode.put("London", "SEA");
        transportMode.put("Australia", "ROAD");
    }

    private static Logistics chooseLogisticsByLocation(String location) {
        String mode = transportMode.get(location);
        logistics = switch (mode) {
            case "SEA" -> new SeaLogistics();
            case "ROAD" -> new RoadLogistics();
            default -> throw new IllegalArgumentException();
        };
        return logistics;
    }
}
