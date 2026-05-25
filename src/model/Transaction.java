package model;

import java.time.LocalDateTime;

public class Transaction {
    private int id;
    private String accountNumber;
    private String type;
    private double amount;
    private LocalDateTime timestamp;

    public Transaction(int id, String accountNumber, String type, double amount, LocalDateTime timestamp) {
        this.id = id;
        this.accountNumber = accountNumber;
        this.type = type;
        this.amount = amount;
        this.timestamp = timestamp;
    }

    @Override
    public String toString() {
        return "[" + timestamp + "] " + type + " ₹" + amount + " on Acc#" + accountNumber;
    }
}