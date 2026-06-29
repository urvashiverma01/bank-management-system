import java.util.ArrayList;
import java.io.*;

public class Bank {
    
    private ArrayList<BankAccount> accounts;
    private String bankName;
    private static int accountCounter = 1001;
    
    // ── CONSTRUCTOR ──────────────────────────────
    public Bank(String bankName) {
        this.bankName = bankName;
        this.accounts = new ArrayList<>();
        loadFromFile(); // load saved accounts on startup
    }
    
    // ── CREATE ACCOUNT ───────────────────────────
    public void createAccount(String holderName, double initialDeposit) {
        if (initialDeposit < 500) {
            System.out.println("Minimum initial deposit is Rs.500!");
            return;
        }
        String accNo = "ACC" + accountCounter++;
        BankAccount account = new BankAccount(accNo, holderName, initialDeposit);
        accounts.add(account);
        saveToFile();
        System.out.println("Account created successfully!");
        System.out.println("Your Account Number is: " + accNo);
    }
    
    // ── FIND ACCOUNT ─────────────────────────────
    public BankAccount findAccount(String accountNumber) {
        for (BankAccount acc : accounts) {
            if (acc.getAccountNumber().equals(accountNumber)) {
                return acc;
            }
        }
        return null;
    }
    
    // ── DEPOSIT ──────────────────────────────────
    public void deposit(String accountNumber, double amount) {
        BankAccount acc = findAccount(accountNumber);
        if (acc == null) {
            System.out.println("Account not found!");
            return;
        }
        acc.deposit(amount);
        saveToFile();
    }
    
    // ── WITHDRAW ─────────────────────────────────
    public void withdraw(String accountNumber, double amount) {
        BankAccount acc = findAccount(accountNumber);
        if (acc == null) {
            System.out.println("Account not found!");
            return;
        }
        acc.withdraw(amount);
        saveToFile();
    }
    
    // ── CHECK BALANCE ─────────────────────────────
    public void checkBalance(String accountNumber) {
        BankAccount acc = findAccount(accountNumber);
        if (acc == null) {
            System.out.println("Account not found!");
            return;
        }
        System.out.println("Account Holder : " + acc.getAccountHolder());
        System.out.println("Balance        : Rs." + acc.getBalance());
    }
    
    // ── TRANSACTION HISTORY ───────────────────────
    public void showHistory(String accountNumber) {
        BankAccount acc = findAccount(accountNumber);
        if (acc == null) {
            System.out.println("Account not found!");
            return;
        }
        acc.printTransactionHistory();
    }
    
    // ── DISPLAY ALL ACCOUNTS ──────────────────────
    public void displayAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts found!");
            return;
        }
        System.out.println("\n══ All Accounts in " + bankName + " ══");
        for (BankAccount acc : accounts) {
            acc.displayAccount();
            System.out.println("──────────────────────────");
        }
    }
    
    // ── SAVE TO FILE ──────────────────────────────
    private void saveToFile() {
        try {
            FileWriter fw = new FileWriter("accounts.txt");
            fw.write(accountCounter + "\n");
            for (BankAccount acc : accounts) {
                fw.write(acc.toFileString() + "\n");
            }
            fw.close();
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }
    
    // ── LOAD FROM FILE ────────────────────────────
    private void loadFromFile() {
        try {
            BufferedReader br = new BufferedReader(new FileReader("accounts.txt"));
            String line = br.readLine();
            if (line != null) accountCounter = Integer.parseInt(line.trim());
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    BankAccount acc = new BankAccount(parts[0], parts[1], Double.parseDouble(parts[2]));
                    accounts.add(acc);
                }
            }
            br.close();
        } catch (IOException e) {
            // first run, no file yet — that's fine!
        }
    }
}