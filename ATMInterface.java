import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * CODSOFT Internship - Task 3: ATM Interface
 * Simulates an ATM machine with deposit, withdrawal, balance check & transaction history.
 */

// BankAccount Class
class BankAccount {
    private final String accountNumber;
    private final String accountHolder;
    private double balance;
    private final List<String> transactionHistory;

    public BankAccount(String accountNumber, String accountHolder, double initialBalance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = initialBalance;
        this.transactionHistory = new ArrayList<>();
        transactionHistory.add("Account opened with balance: Rs." + String.format("%.2f", initialBalance));
    }

    public double getBalance() { return balance; }
    public String getAccountHolder() { return accountHolder; }
    public String getAccountNumber() { return accountNumber; }
    public List<String> getTransactionHistory() { return transactionHistory; }

    public boolean deposit(double amount) {
        if (amount <= 0 || amount > 100000) return false;
        balance += amount;
        transactionHistory.add(String.format("CREDIT  Rs.%10.2f  |  Balance: Rs.%.2f", amount, balance));
        return true;
    }

    public boolean withdraw(double amount) {
        if (amount <= 0 || amount > balance || amount > 20000 || amount % 100 != 0) return false;
        balance -= amount;
        transactionHistory.add(String.format("DEBIT   Rs.%10.2f  |  Balance: Rs.%.2f", amount, balance));
        return true;
    }
}

// ATM Class
class ATM {
    private final BankAccount account;
    private final Scanner scanner;
    private static final String CORRECT_PIN = "1234";

    public ATM(BankAccount account) {
        this.account = account;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        printWelcomeBanner();
        if (!authenticateUser()) {
            System.out.println("\nToo many incorrect attempts. Card blocked. Contact your bank.");
            return;
        }
        boolean running = true;
        while (running) {
            displayMenu();
            int choice = getMenuChoice();
            switch (choice) {
                case 1 -> checkBalance();
                case 2 -> deposit();
                case 3 -> withdraw();
                case 4 -> showTransactionHistory();
                case 5 -> { running = false; exitMessage(); }
                default -> System.out.println("\nInvalid option. Please choose between 1-5.");
            }
        }
    }

    private boolean authenticateUser() {
        System.out.println("\nPlease enter your 4-digit PIN to continue.");
        int attempts = 3;
        while (attempts > 0) {
            System.out.print("   PIN: ");
            String pin = scanner.next().trim();
            if (pin.equals(CORRECT_PIN)) {
                System.out.println("\nAuthentication successful! Welcome, " + account.getAccountHolder() + "!");
                return true;
            }
            attempts--;
            if (attempts > 0) System.out.println("   Incorrect PIN. " + attempts + " attempt(s) remaining.");
        }
        return false;
    }

    private void displayMenu() {
        System.out.println("\n+----------------------------------+");
        System.out.println("|            ATM MENU              |");
        System.out.println("+----------------------------------+");
        System.out.println("|  1. Check Balance                |");
        System.out.println("|  2. Deposit Money                |");
        System.out.println("|  3. Withdraw Money               |");
        System.out.println("|  4. Transaction History          |");
        System.out.println("|  5. Exit                         |");
        System.out.println("+----------------------------------+");
        System.out.print("   Enter your choice (1-5): ");
    }

    private int getMenuChoice() {
        try { return Integer.parseInt(scanner.next().trim()); }
        catch (NumberFormatException e) { return -1; }
    }

    private void checkBalance() {
        System.out.println("\n+----------------------------------+");
        System.out.println("|         ACCOUNT BALANCE          |");
        System.out.println("+----------------------------------+");
        System.out.printf("|  Holder  : %-21s|%n", account.getAccountHolder());
        System.out.printf("|  Acc No  : %-21s|%n", "XXXX-XXXX-" + account.getAccountNumber().substring(account.getAccountNumber().length()-4));
        System.out.printf("|  Balance : Rs.%-18.2f|%n", account.getBalance());
        System.out.println("+----------------------------------+");
    }

    private void deposit() {
        System.out.println("\nDEPOSIT MONEY (Max: Rs.1,00,000 per transaction)");
        System.out.print("   Enter amount to deposit: Rs.");
        try {
            double amount = Double.parseDouble(scanner.next().trim());
            if (amount > 100000) { System.out.println("   Deposit failed! Amount exceeds Rs.1,00,000 limit."); return; }
            if (account.deposit(amount)) {
                System.out.printf("%n   Rs.%.2f successfully deposited! New Balance: Rs.%.2f%n", amount, account.getBalance());
            } else { System.out.println("   Invalid amount. Please enter a positive value."); }
        } catch (NumberFormatException e) { System.out.println("   Invalid amount entered."); }
    }

    private void withdraw() {
        System.out.println("\nWITHDRAW MONEY (Multiples of Rs.100 | Max Rs.20,000)");
        System.out.printf("   Available Balance: Rs.%.2f%n", account.getBalance());
        System.out.print("   Enter amount to withdraw: Rs.");
        try {
            double amount = Double.parseDouble(scanner.next().trim());
            if (amount > account.getBalance()) { System.out.printf("   Insufficient balance! Your balance is Rs.%.2f%n", account.getBalance()); }
            else if (amount > 20000) { System.out.println("   Exceeds daily withdrawal limit of Rs.20,000."); }
            else if (amount % 100 != 0) { System.out.println("   Amount must be in multiples of Rs.100."); }
            else if (account.withdraw(amount)) {
                System.out.printf("%n   Rs.%.2f successfully withdrawn! Remaining Balance: Rs.%.2f%n", amount, account.getBalance());
                System.out.println("   Please collect your cash.");
            } else { System.out.println("   Withdrawal failed. Please try again."); }
        } catch (NumberFormatException e) { System.out.println("   Invalid amount entered."); }
    }

    private void showTransactionHistory() {
        List<String> history = account.getTransactionHistory();
        System.out.println("\n+------------------------------------------------------+");
        System.out.println("|               TRANSACTION HISTORY                   |");
        System.out.println("+------------------------------------------------------+");
        int start = Math.max(0, history.size() - 10);
        for (int i = start; i < history.size(); i++) {
            System.out.printf("|  %2d. %-48s|%n", (i + 1), history.get(i));
        }
        System.out.println("+------------------------------------------------------+");
    }

    private void printWelcomeBanner() {
        System.out.println("+--------------------------------------+");
        System.out.println("|    CODSOFT NATIONAL BANK ATM         |");
        System.out.println("|    CODSOFT Internship Task 3         |");
        System.out.println("+--------------------------------------+");
        System.out.println("  Please insert your card to begin.");
        System.out.println("  (Demo PIN: 1234)");
    }

    private void exitMessage() {
        System.out.println("\n+----------------------------------+");
        System.out.println("|  Thank you for using CODSOFT ATM|");
        System.out.println("|  Please take your card. Goodbye!|");
        System.out.println("+----------------------------------+");
    }
}

// Main Entry Point
public class ATMInterface {
    public static void main(String[] args) {
        BankAccount userAccount = new BankAccount("4111222233334444", "Rahul Sharma", 25000.00);
        ATM atm = new ATM(userAccount);
        atm.start();
    }
}
