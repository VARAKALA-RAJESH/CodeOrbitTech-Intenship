import java.util.ArrayList;
import java.util.Scanner;

class BankAccount {

    private String accountHolder;
    private int accountNumber;
    private double balance;

    private ArrayList<String> transactionHistory = new ArrayList<>();

    // Constructor
    public BankAccount(String accountHolder, int accountNumber, double balance) {
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.balance = balance;

        transactionHistory.add("Account Created with Balance : ₹" + balance);
    }

    // Deposit Method
    public void deposit(double amount) {

        if (amount > 0) {
            balance += amount;
            transactionHistory.add("Deposited : ₹" + amount);
            System.out.println("₹" + amount + " Deposited Successfully.");
        } else {
            System.out.println("Invalid Deposit Amount.");
        }
    }

    // Withdraw Method
    public void withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid Withdrawal Amount.");
        } else if (amount > balance) {
            System.out.println("Insufficient Balance.");
            transactionHistory.add("Failed Withdrawal : ₹" + amount);
        } else {
            balance -= amount;
            transactionHistory.add("Withdrawn : ₹" + amount);
            System.out.println("₹" + amount + " Withdrawn Successfully.");
        }
    }

    // Check Balance
    public void checkBalance() {
        System.out.println("Current Balance : ₹" + balance);
    }

    // Display Account Details
    public void displayAccountDetails() {

        System.out.println("\n========== ACCOUNT DETAILS ==========");
        System.out.println("Account Holder : " + accountHolder);
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Current Balance: ₹" + balance);
    }

    // Transaction History
    public void printTransactionHistory() {

        System.out.println("\n========== TRANSACTION HISTORY ==========");

        for (String transaction : transactionHistory) {
            System.out.println(transaction);
        }
    }
}

public class BankAccountSimulation {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=================================");
        System.out.println("     BANK ACCOUNT SIMULATION");
        System.out.println("=================================");

        System.out.print("Enter Account Holder Name : ");
        String name = sc.nextLine();

        System.out.print("Enter Account Number : ");
        int accountNumber = sc.nextInt();

        System.out.print("Enter Initial Balance : ");
        double balance = sc.nextDouble();

        BankAccount account = new BankAccount(name, accountNumber, balance);

        int choice;

        do {

            System.out.println("\n========== MENU ==========");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Account Details");
            System.out.println("5. Transaction History");
            System.out.println("6. Exit");

            System.out.print("Enter your choice : ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter Deposit Amount : ");
                    double depositAmount = sc.nextDouble();
                    account.deposit(depositAmount);
                    break;

                case 2:

                    System.out.print("Enter Withdrawal Amount : ");
                    double withdrawAmount = sc.nextDouble();
                    account.withdraw(withdrawAmount);
                    break;

                case 3:

                    account.checkBalance();
                    break;

                case 4:

                    account.displayAccountDetails();
                    break;

                case 5:

                    account.printTransactionHistory();
                    break;

                case 6:

                    System.out.println("Thank you for using Bank Account Simulation.");
                    break;

                default:

                    System.out.println("Invalid Choice.");
            }

        } while (choice != 6);

        sc.close();
    }
}
