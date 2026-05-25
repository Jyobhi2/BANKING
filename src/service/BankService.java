package service;

import dao.AccountDAO;
import exception.AccountNotFoundException;
import exception.InsufficientFundsException;
import model.Account;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BankService {
    private AccountDAO dao = new AccountDAO();
    private Map<String, Account> cache = new HashMap<>();

    public void createAccount(Account account) throws SQLException {
        dao.createAccount(account);
        cache.put(account.getAccountNumber(), account);
        System.out.println("Account created: " + account.getAccountNumber());
    }

    public Account getAccount(String accNum) throws SQLException, AccountNotFoundException {
        if (cache.containsKey(accNum)) {
            return cache.get(accNum);
        }

        Account acc = dao.getAccount(accNum);
        if (acc == null) {
            throw new AccountNotFoundException(accNum);
        }

        cache.put(accNum, acc);
        return acc;
    }

    public void deposit(String accNum, double amount) throws SQLException, AccountNotFoundException {
        Account acc = getAccount(accNum);
        acc.deposit(amount);
        dao.updateBalance(accNum, acc.getBalance());
        dao.logTransaction(accNum, "DEPOSIT", amount);
    }

    public void withdraw(String accNum, double amount)
            throws SQLException, AccountNotFoundException, InsufficientFundsException {
        Account acc = getAccount(accNum);
        acc.withdraw(amount);
        dao.updateBalance(accNum, acc.getBalance());
        dao.logTransaction(accNum, "WITHDRAWAL", amount);
    }

    public void transfer(String fromAcc, String toAcc, double amount)
            throws SQLException, AccountNotFoundException, InsufficientFundsException {
        withdraw(fromAcc, amount);
        deposit(toAcc, amount);
        System.out.println("Transfer successful: ₹" + amount + " from " + fromAcc + " to " + toAcc);
    }

    public void deleteAccount(String accNum) throws SQLException, AccountNotFoundException {
        getAccount(accNum);
        dao.deleteAccount(accNum);
        cache.remove(accNum);
        System.out.println("Account deleted: " + accNum);
    }

    public List<Account> getAllAccounts() throws SQLException {
        return dao.getAllAccounts();
    }

    public void printTransactionHistory(String accNum)
            throws SQLException, AccountNotFoundException {
        Account acc = getAccount(accNum);
        if (acc.getTransactionHistory().isEmpty()) {
            System.out.println("No in-session transactions.");
        } else {
            for (String record : acc.getTransactionHistory()) {
                System.out.println(record);
            }
        }
    }
}