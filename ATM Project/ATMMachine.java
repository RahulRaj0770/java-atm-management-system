import java.util.*;

class ATM {

    float balance = 0;
    final int PIN = 5674;
    Scanner sc = new Scanner(System.in);

    public void checkPin() {
        System.out.print("Enter your PIN: ");
        int enteredPin = sc.nextInt();

        if (enteredPin == PIN) {
            menu();
        } else {
            System.out.println("Invalid PIN");
        }
    }

    public void menu() {

        System.out.println("\n===== ATM MENU =====");
        System.out.println("1. Check Account Balance");
        System.out.println("2. Withdraw Money");
        System.out.println("3. Deposit Money");
        System.out.println("4. Exit");
        System.out.print("Enter your choice: ");

        int opt = sc.nextInt();

        if (opt == 1) {
            checkBalance();
        } else if (opt == 2) {
            withdrawMoney();
        } else if (opt == 3) {
            depositMoney();
        } else if (opt == 4) {
            System.out.println("Thank you for using the ATM.");
            return;
        } else {
            System.out.println("Invalid Choice");
            menu();
        }
    }

    public void checkBalance() {
        System.out.println("Current Balance: " + balance);
        menu();
    }

    public void withdrawMoney() {
        System.out.print("Enter Amount to Withdraw: ");
        float amount = sc.nextFloat();

        if (amount > balance) {
            System.out.println("Insufficient Balance");
        } else {
            balance = balance - amount;
            System.out.println("Withdrawal Successful");
        }

        menu();
    }

    public void depositMoney() {
        System.out.print("Enter Amount to Deposit: ");
        float amount = sc.nextFloat();

        balance = balance + amount;

        System.out.println("Money Deposited Successfully");
        menu();
    }
}

public class ATMMachine {

    public static void main(String[] args) {

        ATM obj = new ATM();
        obj.checkPin();
    }
}
