import java.util.Scanner;

public class FinSafeApp {
    
    // variables for the account
    static String accountHolder = "Anoop";
    static double balance = 1000.0;
    
    // array to store last 5 transactions
    static double[] history = new double[5];
    static int historyCount = 0;
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        while (true) {
            System.out.println("\n=== FinSafe Menu ===");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. View Mini Statement");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");
            
            int choice = sc.nextInt();
            
            if (choice == 1) {
                System.out.print("Enter amount: ");
                double amt = sc.nextDouble();
                
                if (amt > 0 && amt <= 1000000) {
                    balance = balance + amt;
                    addHistory(amt);
                    System.out.println("Deposited: " + amt);
                } else {
                    System.out.println("Invalid amount!");
                }
            } 
            else if (choice == 2) {
                System.out.print("Enter amount: ");
                double amt = sc.nextDouble();
                
                if (amt > 0) {
                    if (amt <= balance) {
                        balance = balance - amt;
                        addHistory(-amt);
                        System.out.println("Withdrawn: " + amt);
                    } else {
                        System.out.println("Insufficient balance. Available: Rs." + balance);
                    }
                } else {
                    System.out.println("Amount must be greater than zero");
                }
            } 
            else if (choice == 3) {
                System.out.println("\nMini Statement for " + accountHolder);
                if (historyCount == 0) {
                    System.out.println("No transactions yet.");
                } else {
                    for (int i = 0; i < historyCount; i++) {
                        if (history[i] > 0) {
                            System.out.println("Credit: Rs." + history[i]);
                        } else {
                            System.out.println("Debit: Rs." + (-history[i]));
                        }
                    }
                }
                System.out.println("Current Balance: Rs." + balance + "\n");
            } 
            else if (choice == 4) {
                System.out.println("Thank you for using FinSafe!");
                break;
            } 
            else {
                System.out.println("Invalid option. Choose 1-4.");
            }
        }
        
        sc.close();
    }
    
    // method to add transaction to history
    static void addHistory(double amt) {
        if (historyCount < 5) {
            history[historyCount] = amt;
            historyCount++;
        } else {
            // shift everything to the left to make space
            for (int i = 0; i < 4; i++) {
                history[i] = history[i+1];
            }
            history[4] = amt;
        }
    }
}