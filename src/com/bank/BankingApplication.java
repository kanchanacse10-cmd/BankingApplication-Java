package com.bank;

import java.util.Scanner;

public class BankingApplication {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String accountHolderName = "";
        double balance = 0;

        int choice;

        while (true) {

            System.out.println("===== BANKING APPLICATION =====");

            System.out.println("1. Create Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Check Balance");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();

            switch (choice) {

            case 1:

                scanner.nextLine();

                System.out.print("Enter Account Holder Name: ");

                accountHolderName = scanner.nextLine();

                System.out.print("Enter Initial Deposit: ");

                balance = scanner.nextDouble();

                System.out.println("Account Created Successfully!");

                break;

            case 2:

                System.out.print("Enter Deposit Amount: ");

                double depositAmount = scanner.nextDouble();

                balance = balance + depositAmount;

                System.out.println("Money Deposited Successfully!");

                break;

            case 3:

                System.out.print("Enter Withdrawal Amount: ");

                double withdrawAmount = scanner.nextDouble();

                if (withdrawAmount <= balance) {

                    balance = balance - withdrawAmount;

                    System.out.println("Withdrawal Successful!");

                } else {

                    System.out.println("Insufficient Balance!");

                }

                break;

            case 4:

                System.out.println("----- ACCOUNT DETAILS -----");

                System.out.println("Account Holder: " + accountHolderName);

                System.out.println("Current Balance: ₹" + balance);

                break;

            case 5:

                System.out.println("Thank you for using Banking Application!");

                scanner.close();

                System.exit(0);

                break;

            default:

                System.out.println("Invalid Choice");

            }

        }

    }

}