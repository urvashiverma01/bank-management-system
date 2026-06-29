import java.util.Scanner;

public class Main {
    
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank("Nova National Bank");
        
        System.out.println("╔══════════════════════════════════╗");
        System.out.println("║   Welcome to Nova National Bank  ║");
        System.out.println("╚══════════════════════════════════╝");
        
        while (true) {
            System.out.println("\n══ MAIN MENU ══");
            System.out.println("1. Create New Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Check Balance");
            System.out.println("5. Transaction History");
            System.out.println("6. View All Accounts");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");
            
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline
            
            switch (choice) {
                case 1:
                    System.out.print("Enter account holder name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter initial deposit amount: Rs.");
                    double initDeposit = sc.nextDouble();
                    bank.createAccount(name, initDeposit);
                    break;
                    
                case 2:
                    System.out.print("Enter account number: ");
                    String accNo2 = sc.nextLine();
                    System.out.print("Enter deposit amount: Rs.");
                    double depAmt = sc.nextDouble();
                    bank.deposit(accNo2, depAmt);
                    break;
                    
                case 3:
                    System.out.print("Enter account number: ");
                    String accNo3 = sc.nextLine();
                    System.out.print("Enter withdrawal amount: Rs.");
                    double withAmt = sc.nextDouble();
                    bank.withdraw(accNo3, withAmt);
                    break;
                    
                case 4:
                    System.out.print("Enter account number: ");
                    String accNo4 = sc.nextLine();
                    bank.checkBalance(accNo4);
                    break;
                    
                case 5:
                    System.out.print("Enter account number: ");
                    String accNo5 = sc.nextLine();
                    bank.showHistory(accNo5);
                    break;
                    
                case 6:
                    bank.displayAllAccounts();
                    break;
                    
                case 7:
                    System.out.println("Thank you for banking with us!");
                    sc.close();
                    System.exit(0);
                    break;
                    
                default:
                    System.out.println("Invalid choice! Please enter 1-7.");
            }
        }
    }
}