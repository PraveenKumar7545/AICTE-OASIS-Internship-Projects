import java.util.*;

public class ATM {
    private static double accountBalance = 5000.0;
    private static ArrayList<String> transactionHistory = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);
    private static String currentUser = "";
    
    public static void main(String[] args) {
        System.out.println(" ATM SYSTEM ");
        System.out.println("===============");
        
        if(authenticateUser()) {
            showMainMenu();
        }
    }
    
    public static boolean authenticateUser() {
        System.out.print("Enter Account Number: ");
        String accountNumber = scanner.nextLine();
        System.out.print("Enter PIN: ");
        String pin = scanner.nextLine();
        
        if(accountNumber.equals("789456123") && pin.equals("7890")) {
            currentUser = "Customer";
            System.out.println("Authentication Successful!");
            return true;
        } else {
            System.out.println("Authentication Failed - Invalid Credentials");
            return false;
        }
    }
    
    public static void showMainMenu() {
        int userChoice;
        do {
            System.out.println("\nMAIN MENU");
            System.out.println("1. Check Balance");
            System.out.println("2. Withdraw Cash");
            System.out.println("3. Deposit Cash"); 
            System.out.println("4. Transfer Funds");
            System.out.println("5. View Transaction History");
            System.out.println("6. Exit");
            System.out.print("Select Option: ");
            
            userChoice = scanner.nextInt();
            
            switch(userChoice) {
                case 1: checkBalance(); break;
                case 2: withdrawCash(); break;
                case 3: depositCash(); break;
                case 4: transferFunds(); break;
                case 5: viewTransactions(); break;
                case 6: exitSystem(); break;
                default: System.out.println("Invalid Option Selected!");
            }
        } while(userChoice != 6);
    }
    
    public static void checkBalance() {
        System.out.println("Current Balance: Rs." + accountBalance);
        transactionHistory.add("Balance Check: Rs." + accountBalance);
    }
    
    public static void withdrawCash() {
        System.out.print("Enter Withdrawal Amount: Rs.");
        double amount = scanner.nextDouble();
        
        if(amount > 0 && amount <= accountBalance) {
            accountBalance -= amount;
            System.out.println("Withdrawal Successful: Rs." + amount);
            transactionHistory.add("Cash Withdrawal: Rs." + amount);
        } else {
            System.out.println("Transaction Failed - Invalid Amount");
        }
    }
    
    public static void depositCash() {
        System.out.print("Enter Deposit Amount: Rs.");
        double amount = scanner.nextDouble();
        
        if(amount > 0) {
            accountBalance += amount;
            System.out.println("Deposit Successful: Rs." + amount);
            transactionHistory.add("Cash Deposit: Rs." + amount);
        } else {
            System.out.println("Invalid Deposit Amount");
        }
    }
    
    public static void transferFunds() {
        System.out.print("Enter Transfer Amount: Rs.");
        double amount = scanner.nextDouble();
        scanner.nextLine(); // Clear buffer
        
        System.out.print("Enter Beneficiary Account: ");
        String beneficiary = scanner.nextLine();
        
        if(amount > 0 && amount <= accountBalance) {
            accountBalance -= amount;
            System.out.println("Transfer Successful: Rs." + amount + " to " + beneficiary);
            transactionHistory.add("Fund Transfer: Rs." + amount + " to " + beneficiary);
        } else {
            System.out.println("Transfer Failed - Insufficient Balance");
        }
    }
    
    public static void viewTransactions() {
        System.out.println("\nTRANSACTION HISTORY");
        System.out.println("===================");
        if(transactionHistory.isEmpty()) {
            System.out.println("No transactions found");
        } else {
            for(int i = 0; i < transactionHistory.size(); i++) {
                System.out.println((i+1) + ". " + transactionHistory.get(i));
            }
        }
        System.out.println("Current Balance: Rs." + accountBalance);
    }
    
    public static void exitSystem() {
        System.out.println("Thank you for using our ATM Service");
        scanner.close();
    }
}