package com.tripati.elc;

import java.util.Scanner;

import com.tripati.blc.Bank;

public class BankCustomer {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Bank customer = new Bank();

        // Welcome Message
        System.out.println("===== Welcome to " + Bank.bankName + " =====");

        // Taking Customer Details
        System.out.print("Enter Customer Name : ");
        String name = scanner.nextLine();

        System.out.print("Enter Account Number : ");
        int accNumber = scanner.nextInt();

        System.out.print("Enter Opening Balance : ");
        double balance = scanner.nextDouble();

        customer.setCustomerDeatils(name, accNumber, balance);

        // Infinite Loop Menu
        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Display Customer Details");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter deposit amount: ");
                    double depositAmount = scanner.nextDouble();
                    customer.deposit(depositAmount);
                    break;

                case 2:
                    System.out.print("Enter withdrawal amount: ");
                    double withdrawAmount = scanner.nextDouble();
                    customer.withdraw(withdrawAmount);
                    break;

                case 3:
                    System.out.println("Current Balance: ₹" + customer.getCurrentBalance());
                    break;

                case 4:
                    System.out.println(customer.displayDetails());
                    break;

                case 5:
                    System.out.println("Thank you for banking with " + Bank.bankName + "!");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice! Please select from the menu.");
                    scanner.close();
            }
        }
    }


		

	}


