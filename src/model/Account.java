package model;

import exception.InsufficientFundsException;
import java.util.ArrayList;
import java.util.List;

public abstract class Account {
    private String accountNumber;
    private String holderName;
    private double balance;
    private List<String> transactionHistory;

    public Account(String accountNumber, String holderName, double initialBalance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = initialBalance;
        this.transactionHistory = new ArrayList<>();
    }

    public abstract String getAccountType();

    public void deposit(double amount) {
        if (amount <= 0) {
            return;
        }
        balance += amount;
        addTransaction("DEPOSIT: +" + amount + " | Balance: " + balance);
    }

    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount <= 0) {
            return;
        }
        if (amount > balance) {
            throw new InsufficientFundsException(
                "Insufficient funds. Available: " + balance + ", Requested: " + amount
            );
        }
        balance -= amount;
        addTransaction("WITHDRAWAL: -" + amount + " | Balance: " + balance);
    }

    protected void addTransaction(String record) {
        transactionHistory.add(record);
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBalance() {
        return balance;
    }

    public List<String> getTransactionHistory() {
        return transactionHistory;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    @Override
    public String toString() {
        return "[" + getAccountType() + "] " + holderName + " | Acc#: " + accountNumber + " | Balance: ₹" + balance;
    }
}