import java.util.ArrayList;

public class BankAccount {
    
    // ── ATTRIBUTES ──────────────────────────────
    private String accountNumber;
    private String accountHolder;
    private double balance;
    private ArrayList<String> transactionHistory;
    
    // ── CONSTRUCTOR ──────────────────────────────
    public BankAccount(String accountNumber, String accountHolder, double initialDeposit) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = initialDeposit;
        this.transactionHistory = new ArrayList<>();
        transactionHistory.add("Account created with initial deposit: Rs." + initialDeposit);
    }
    
    // ── DEPOSIT ──────────────────────────────────
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid deposit amount!");
            return;
        }
        balance += amount;
        transactionHistory.add("Deposited: Rs." + amount + " | Balance: Rs." + balance);
        System.out.println("Rs." + amount + " deposited successfully!");
    }
    
    // ── WITHDRAW ─────────────────────────────────
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount!");
            return;
        }
        if (amount > balance) {
            System.out.println("Insufficient balance! Current balance: Rs." + balance);
            return;
        }
        balance -= amount;
        transactionHistory.add("Withdrawn: Rs." + amount + " | Balance: Rs." + balance);
        System.out.println("Rs." + amount + " withdrawn successfully!");
    }
    
    // ── GETTERS ───────────────────────────────────
    public String getAccountNumber() { return accountNumber; }
    public String getAccountHolder() { return accountHolder; }
    public double getBalance() { return balance; }
    
    // ── TRANSACTION HISTORY ───────────────────────
    public void printTransactionHistory() {
        System.out.println("\n── Transaction History for " + accountHolder + " ──");
        for (String t : transactionHistory) {
            System.out.println("  → " + t);
        }
    }
    
    // ── DISPLAY ACCOUNT ───────────────────────────
    public void displayAccount() {
        System.out.println("Account No : " + accountNumber);
        System.out.println("Holder     : " + accountHolder);
        System.out.println("Balance    : Rs." + balance);
    }
    
    // ── TO STRING (for saving to file) ────────────
    public String toFileString() {
        return accountNumber + "," + accountHolder + "," + balance;
    }
}