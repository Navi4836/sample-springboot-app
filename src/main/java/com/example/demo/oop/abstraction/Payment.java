package com.example.demo.oop.abstraction;

public interface Payment {
    void pay(double amount);

    default void logTransaction() {
        System.out.println("Logging transaction !");
    }

    static void auditTransaction() {
        System.out.println("Audit");
    }
}

class CreditCard implements Payment {

    @Override
    public void pay(double amount) {
        logTransaction();
        System.out.println("Paying amount " + amount + " through credit card.");
    }
}

class UPI implements Payment {

    @Override
    public void pay(double amount) {
        logTransaction();
        System.out.println("Paying amount " + amount + " through UPI.");
        Payment.auditTransaction();
    }
}

class Main {

}