
package BankingApplication;

import java.util.Scanner;

public class BankingApplication {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to BankTest Application");

        System.out.println("Enter Username:");
        String username = sc.nextLine();

        System.out.println("Enter Password:");
        String password = sc.nextLine();

        if (username.equals("admin") && password.equals("1234")) {

            System.out.println("Login Successful!");

            System.out.println("Account Holder: Swathi");
            System.out.println("Account Number: 1234567890");
            System.out.println("Account Type: Savings");

            double balance = 25000;

            System.out.println("Account Balance: Rs. " + balance);

            System.out.println("Enter Transfer Amount:");
            double amount = sc.nextDouble();

            if (amount > 0 && amount <= balance) {

                balance = balance - amount;

                System.out.println("Transfer Successful!");
                System.out.println("Transaction: Fund Transfer");
                System.out.println("Transferred Amount: Rs. " + amount);
                System.out.println("Remaining Balance: Rs. " + balance);

            } else {

                System.out.println("Insufficient Balance or Invalid Amount");

            }

            System.out.println("Thank you for using BankTest!");
            System.out.println("Logged out successfully.");

        } else {

            System.out.println("Invalid Username or Password");

        }

        sc.close();
    }
}
