package java1;
import java.util.Scanner;

public class Bank {

    static int deposit(int balance, int amount) {
        balance = balance + amount;
        return balance;
    }

    static int withdraw(int balance, int amount) {
        if (amount > balance) {
            System.out.println("Insufficient balance");
        } else {
            balance = balance - amount;
            System.out.println("Withdraw successful. Remaining balance: " + balance);
        }
        return balance;
    }
    
    static void checkBalance(int balance) {
        System.out.println("Current balance: " + balance);
    }

    static void fd(int balance, int year) {
        int interest = 7 * year * balance / 100;
        System.out.println("Interest you will get after doing FD is: " + interest);
        System.out.println("Total amount you will get is: " + (balance + interest));
    }

    public static void main(String[] args) {

        int balance = 10000;
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Withdraw");
        System.out.println("2. Deposit");
        System.out.println("3. Check Balance");
        System.out.println("4. FD");
        System.out.print("Enter your choice: ");

        int choice = sc.nextInt();

        switch (choice) {

        case 1:
            System.out.print("Enter amount to withdraw: ");
            int withdrawAmt = sc.nextInt();
            balance = withdraw(balance, withdrawAmt);
            break;

        case 2:
            System.out.print("Enter amount to deposit: ");
            int depositAmt = sc.nextInt();
            balance = deposit(balance, depositAmt);
            System.out.println("Deposit successful. Current balance: " + balance);
            break;

        case 3:
            checkBalance(balance);
            break;

        case 4:
            System.out.print("Enter the number of years: ");
            int year = sc.nextInt();
            fd(balance, year);
            break;

        default:
            System.out.println("Invalid choice");
        }

        sc.close();
    }
}