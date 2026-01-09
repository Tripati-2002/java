package com.tripati.blc;

public class Bank {
 private String customerName;
 private int accountNumber;
 private double currentBalance;

 // Static fields (public, initialized at declaration)
 public static String bankName = "ICICI Bank";
 public static String bankAddress = "MG Road, Mumbai";
 public static String bankIFSCCode = "ICIC0001234";

 // 1. setCustomerDetails()
 public void setCustomerDeatils(String name, int accNumber, double balance) {
     if (balance <= 0) {
         System.out.println("Opening balance must be greater than zero!");
         System.exit(0);
     }
     this.customerName = name;
     this.accountNumber = accNumber;
     this.currentBalance = balance;
     System.out.println("\nCustomer account created successfully!");
 }

 // 2. withdraw()
 public void withdraw(double amount) {
     if (amount > currentBalance) {
         System.out.println("You have insufficient balance!");
         System.exit(0);
     }
     currentBalance -= amount;
     System.out.println("Withdrawal successful! ₹" + amount + " debited.");
 }

 // 3. deposit()
 public void deposit(double amount) {
     if (amount <= 0) {
         System.out.println("Deposit amount should be greater than zero!");
         System.exit(0);
     }
     currentBalance += amount;
     System.out.println("Deposit successful! ₹" + amount + " credited.");
 }

 // 4. getCurrentBalance()
 public double getCurrentBalance() {
     return currentBalance;
 }

 // 5. displayDetails()
 public String displayDetails() {
     return "Customer [Name=" + customerName + ", AccountNumber=" + accountNumber + ", Balance=" + currentBalance + "]";
 }
 }
 

