package com.example.demo.oop;

public class Trade {
    private final String tradeId;
    private double price;
    private int quantity;

    public Trade(String tradeId, double price, int quantity) {
        this.tradeId = tradeId;
        setPrice(price);
        setQuantity(quantity);
    }

    public void setPrice(double price) {
        if (price <= 0) throw new IllegalArgumentException("Invalid price");
        this.price = price;
    }

    public void setQuantity(int quantity) {
        if (quantity <= 0) throw new IllegalArgumentException("Invalid quantity");
        this.quantity = quantity;
    }

    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }
}
