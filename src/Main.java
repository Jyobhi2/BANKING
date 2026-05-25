import db.DBConnection;
import ui.BankMenu;

public class Main {
    public static void main(String[] args) {
        try {
            DBConnection.getConnection();
            System.out.println("Database connected.");
            new BankMenu().start();
        } catch (Exception e) {
            System.out.println("Startup failed: " + e.getMessage());
        } finally {
            DBConnection.closeConnection();
        }
    }
}