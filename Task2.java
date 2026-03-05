import java.util.ArrayList;
import java.util.Scanner;

public class task2 {

    static Scanner sc = new Scanner(System.in);
    static String userId = "admin";
    static String pin = "1234";
    static double balance = 50000.0;
    static ArrayList<String> transactions = new ArrayList<>();

    public static void main(String[] args) {

        System.out.println("===== WELCOME TO ATM =====");

        System.out.print("Enter User ID: ");
        String id = sc.next();

        System.out.print("Enter PIN: ");
        String enteredPin = sc.next();

        if (id.equals(userId) && enteredPin.equals(pin)) {

            int choice;

            do {
                System.out.println("\n1. Transaction History");
                System.out.println("2. Withdraw");
                System.out.println("3. Deposit");
                System.out.println("4. Transfer");
                System.out.println("5. Quit");
                System.out.print("Enter choice: ");

                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        showHistory();
                        break;

                    case 2:
                        withdraw();
                        break;

                    case 3:
                        deposit();
                        break;

                    case 4:
                        transfer();
                        break;

                    case 5:
                        System.out.println("Thank you for using ATM!");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } while (choice != 5);

        } else {
            System.out.println("Invalid User ID or PIN!");
        }

        sc.close();
    }

    static void showHistory() {
        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
        } else {
            for (String t : transactions) {
                System.out.println(t);
            }
        }
    }

    static void withdraw() {
        System.out.print("Enter amount to withdraw: ");
        double amount = sc.nextDouble();

        if (amount <= balance) {
            balance -= amount;
            transactions.add("Withdraw: ₹" + amount);
            System.out.println("Withdraw Successful!");
            System.out.println("Remaining Balance: ₹" + balance);
        } else {
            System.out.println("Insufficient Balance!");
        }
    }

    static void deposit() {
        System.out.print("Enter amount to deposit: ");
        double amount = sc.nextDouble();

        balance += amount;
        transactions.add("Deposit: ₹" + amount);
        System.out.println("Deposit Successful!");
        System.out.println("Current Balance: ₹" + balance);
    }

    static void transfer() {
        System.out.print("Enter recipient account number: ");
        String recipient = sc.next();

        System.out.print("Enter amount to transfer: ");
        double amount = sc.nextDouble();

        if (amount <= balance) {
            balance -= amount;
            transactions.add("Transfer to " + recipient + ": ₹" + amount);
            System.out.println("Transfer Successful!");
            System.out.println("Remaining Balance: ₹" + balance);
        } else {
            System.out.println("Insufficient Balance!");
        }
    }
}