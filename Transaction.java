package com.tradesphere;

public class Transaction {

    private String stockName;
    private String type;
    private int quantity;
    private double amount;

    public Transaction(String stockName, String type, int quantity, double amount) {
        this.stockName = stockName;
        this.type = type;
        this.quantity = quantity;
        this.amount = amount;
    }

    public void displayTransaction() {
        System.out.println(type + " " + quantity + " shares of "
                + stockName + " | Amount: " + amount);
    }
}