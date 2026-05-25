package ui;

import exception.AccountNotFoundException;
import exception.InsufficientFundsException;
import model.CurrentAccount;
import model.SavingsAccount;
import service.BankService;

import java.sql.SQLException;
import java.util.Scanner;
import java.util.UUID;

public class BankMenu {
    private BankService service = new BankService();
    private Scanner sc = new Scanner(System.in);

    public void start() {
        System.out.println("==============================");
        System.out.println("  WELCOME TO JAVA BANK SYSTEM ");
        System.out.println("==============================");

        while (true) {
            System.out.println("\n1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transfer");
            System.out.println("5. Check Balance");
            System.out.println("6. View All Accounts");
            System.out.println("7. Delete Account");
            System.out.println("8. Transaction History");
            System.out.println("9. Exit");
            System.out.print("Choose option: ");

            int choice = Integer.parseInt(sc.nextLine().trim());

            try {
                switch (choice) {
                    case 1 -> createAccount();
                    case 2 -> deposit();
                    case 3 -> withdraw();
                    case 4 -> transfer();
                    case 5 -> checkBalance();
                    case 6 -> viewAll();
                    case 7 -> deleteAccount();
                    case 8 -> transactionHistory();
                    case 9 -> {
                        System.out.println("Goodbye!");
                        return;
                    }
                    default -> System.out.println("Invalid choice.");
                }
            } catch (AccountNotFoundException | InsufficientFundsException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (SQLException e) {
                System.out.println("Database error: " + e.getMessage());
            }
        }
    }

    private void createAccount() throws SQLException {
        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Type (1=Savings, 2=Current): ");
        int type = Integer.parseInt(sc.nextLine());

        System.out.print("Initial Deposit: ₹");
        double amount = Double.parseDouble(sc.nextLine());

        String accNum = "ACC" + UUID.randomUUID().toString().substring(0, 6).toUpperCase();

        if (type == 1) {
            service.createAccount(new SavingsAccount(accNum, name, amount));
        } else {
            service.createAccount(new CurrentAccount(accNum, name, amount, 5000));
        }

        System.out.println("Your account number: " + accNum);
    }

    private void deposit() throws SQLException, AccountNotFoundException {
        System.out.print("Account Number: ");
        String acc = sc.nextLine();

        System.out.print("Amount: ₹");
        double amount = Double.parseDouble(sc.nextLine());

        service.deposit(acc, amount);
        System.out.println("Deposited ₹" + amount);
    }

    private void withdraw() throws SQLException, AccountNotFoundException, InsufficientFundsException {
        System.out.print("Account Number: ");
        String acc = sc.nextLine();

        System.out.print("Amount: ₹");
        double amount = Double.parseDouble(sc.nextLine());

        service.withdraw(acc, amount);
        System.out.println("Withdrawn ₹" + amount);
    }

    private void transfer() throws SQLException, AccountNotFoundException, InsufficientFundsException {
        System.out.print("From Account: ");
        String from = sc.nextLine();

        System.out.print("To Account: ");
        String to = sc.nextLine();

        System.out.print("Amount: ₹");
        double amount = Double.parseDouble(sc.nextLine());

        service.transfer(from, to, amount);
    }

    private void checkBalance() throws SQLException, AccountNotFoundException {
        System.out.print("Account Number: ");
        String acc = sc.nextLine();
        System.out.println(service.getAccount(acc));
    }

    private void viewAll() throws SQLException {
        service.getAllAccounts().forEach(System.out::println);
    }

    private void deleteAccount() throws SQLException, AccountNotFoundException {
        System.out.print("Account Number: ");
        String acc = sc.nextLine();
        service.deleteAccount(acc);
    }

    private void transactionHistory() throws SQLException, AccountNotFoundException {
        System.out.print("Account Number: ");
        String acc = sc.nextLine();
        service.printTransactionHistory(acc);
    }
}