package com.tradesphere;

public class User {

    private String userName;
    private double balance;

    public User(String userName, double balance) {
        this.userName = userName;
        this.balance = balance;
    }

    public String getUserName() {
        return userName;
    }

    public double getBalance() {
        return balance;
    }

    public void deductBalance(double amount) {
        balance = balance - amount;
    }

    public void addBalance(double amount) {
        balance = balance + amount;
    }
}