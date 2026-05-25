package model;

import exception.InsufficientFundsException;

public class CurrentAccount extends Account {
    private double overdraftLimit;

    public CurrentAccount(String accountNumber, String holderName, double initialBalance, double overdraftLimit) {
        super(accountNumber, holderName, initialBalance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public String getAccountType() {
        return "CURRENT";
    }

    @Override
    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount <= 0) {
            return;
        }
        if (amount > getBalance() + overdraftLimit) {
            throw new InsufficientFundsException(
                "Exceeds overdraft limit. Available: " + (getBalance() + overdraftLimit)
            );
        }
        setBalance(getBalance() - amount);
        addTransaction("WITHDRAWAL: -" + amount + " | Balance: " + getBalance());
    }

    public double getOverdraftLimit() {
        return overdraftLimit;
    }
}