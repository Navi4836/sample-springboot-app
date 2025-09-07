package com.example.demo.oop.inheritance;

public class BankAccount {
    private String accountHolder;
    private double balance;

    public BankAccount(String accountHolder, double balance) {
        this.balance = balance;
        this.accountHolder = accountHolder;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        }
    }

    public void displayBalance() {
        System.out.println(accountHolder + "'s Balance: " + balance);
    }

    public double getBalance() {
        return balance;
    }

    public String getAccountHolder() {
        return accountHolder;
    }
}

class SavingsAccount extends BankAccount {
    private double interestRate;

    public SavingsAccount(String holder, double balance, double interestRate) {
        super(holder, balance);
        this.interestRate = interestRate;
    }

    public void applyInterest() {
        double balanceWithInterest = getBalance() * interestRate / 100;
        deposit(balanceWithInterest);
    }
}

class CurrentAccount extends BankAccount {
    private double overdraftLimit;

    public CurrentAccount(String holder, double balance, double overdraftLimit) {
        super(holder, balance);
        this.overdraftLimit = overdraftLimit;
    }

    public void withdraw(double amount) {
        if (getBalance() + overdraftLimit >= amount) {
            withdraw(amount);
        } else {
            System.out.println("Overdraft limit exceeded!");
        }
    }
}