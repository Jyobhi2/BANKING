package model;

public class SavingsAccount extends Account {
    private static final double INTEREST_RATE = 0.04;

    public SavingsAccount(String accountNumber, String holderName, double initialBalance) {
        super(accountNumber, holderName, initialBalance);
    }

    @Override
    public String getAccountType() {
        return "SAVINGS";
    }

    public double calculateInterest() {
        return getBalance() * INTEREST_RATE;
    }
}