package dao;

import db.DBConnection;
import model.Account;
import model.CurrentAccount;
import model.SavingsAccount;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AccountDAO {

    public void createAccount(Account account) throws SQLException {
        String sql = "INSERT INTO accounts (account_number, holder_name, account_type, balance) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setString(1, account.getAccountNumber());
            ps.setString(2, account.getHolderName());
            ps.setString(3, account.getAccountType());
            ps.setDouble(4, account.getBalance());
            ps.executeUpdate();
        }
    }

    public Account getAccount(String accountNumber) throws SQLException {
        String sql = "SELECT * FROM accounts WHERE account_number = ?";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setString(1, accountNumber);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String type = rs.getString("account_type");
                String name = rs.getString("holder_name");
                double bal = rs.getDouble("balance");

                if ("SAVINGS".equals(type)) {
                    return new SavingsAccount(accountNumber, name, bal);
                } else {
                    return new CurrentAccount(accountNumber, name, bal, 5000);
                }
            }
        }
        return null;
    }

    public void updateBalance(String accountNumber, double newBalance) throws SQLException {
        String sql = "UPDATE accounts SET balance = ? WHERE account_number = ?";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setDouble(1, newBalance);
            ps.setString(2, accountNumber);
            ps.executeUpdate();
        }
    }

    public void deleteAccount(String accountNumber) throws SQLException {
        String sql = "DELETE FROM accounts WHERE account_number = ?";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setString(1, accountNumber);
            ps.executeUpdate();
        }
    }

    public List<Account> getAllAccounts() throws SQLException {
        List<Account> list = new ArrayList<>();
        String sql = "SELECT * FROM accounts";

        try (Statement st = DBConnection.getConnection().createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                String num = rs.getString("account_number");
                String name = rs.getString("holder_name");
                String type = rs.getString("account_type");
                double bal = rs.getDouble("balance");

                if ("SAVINGS".equals(type)) {
                    list.add(new SavingsAccount(num, name, bal));
                } else {
                    list.add(new CurrentAccount(num, name, bal, 5000));
                }
            }
        }
        return list;
    }

    public void logTransaction(String accountNumber, String type, double amount) throws SQLException {
        String sql = "INSERT INTO transactions (account_number, type, amount) VALUES (?, ?, ?)";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setString(1, accountNumber);
            ps.setString(2, type);
            ps.setDouble(3, amount);
            ps.executeUpdate();
        }
    }
}