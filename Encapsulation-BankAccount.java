// # Bank Account Management System
// ## Concept
// Encapsulation in Java
// ## Problem Statement
// Develop a banking application where customers can create an account, deposit money, withdraw money, and check their account balance.
// The account balance should not be directly accessible or modified by outside classes.

// ## Requirements
// 1. Create a class named `BankAccount`.
// 2. Declare `accountNumber`, `holderName`, and `balance` as private variables.
// 3. Create a constructor to initialize account details.
// 4. Create getter methods to access account information.
// 5. Implement `deposit()` to add money.
// 6. Implement `withdraw()` to withdraw money.
// 7. Prevent withdrawing more money than the available balance.
// 8. Prevent depositing or withdrawing negative amounts.
// 9. Create a `displayBalance()` method.

// ## Sample Input
// 12345
// Arun
// 5000
// 2
// 1 2000
// 2 1000
// ```

// ## Expected Output
// Account Number: 12345
// Account Holder: Arun
// Initial Balance: 5000
// Deposited: 2000
// Withdrawn: 1000
// Final Balance: 6000

// ## Concepts Practiced
// - Encapsulation
// - Data Hiding
// - Private Variables
// - Constructors
// - Getter Methods
// - Conditional Statements
// - Object Creation
// - Methods and Validation


import java.util.*;
class BankAccount {
    private int accountNumber;
    private String holderName;
    private double balance;

    // Constructor
    BankAccount(int accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    // Getter methods
    public int getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBalance() {
        return balance;
    }

    // Deposit
    public void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount");
        }
    }

    // Withdraw
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance = balance - amount;
            System.out.println("Withdrawn: " + amount);
        } else if (amount <= 0) {
            System.out.println("Invalid withdraw amount");
        } else {
            System.out.println("Insufficient Balance");
        }
    }

    public void displayBalance() {
        System.out.println("Final Balance: " + balance);
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int acno = sc.nextInt();
        String name = sc.next();
        double balance = sc.nextDouble();

        BankAccount ob = new BankAccount(acno, name, balance);

        System.out.println("Account Number: " + ob.getAccountNumber());
        System.out.println("Account Holder: " + ob.getHolderName());
        System.out.println("Initial Balance: " + ob.getBalance());

        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {

            int choice = sc.nextInt();
            double amount = sc.nextDouble();

            if (choice == 1) {
                ob.deposit(amount);
            } 
            else if (choice == 2) {
                ob.withdraw(amount);
            }
        }

        ob.displayBalance();
    }
}
