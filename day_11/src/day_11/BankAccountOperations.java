package day_11;

import java.util.Scanner;

class BankAccount {
	    int accountNumber;
	    String holderName;
	    double balance;

	    public void deposit(double amount) {
	        if (amount > 0) {
	            balance += amount;
	        } else {
	            System.out.println("Deposit amount must be positive.");
	        }
	    }

	    public void withdraw(double amount) {
	        if (amount <= balance) {
	            if (amount > 0) {
	                balance -= amount;
	            } else {
	                System.out.println("Withdrawal amount must be positive.");
	            }
	        } else {
	            System.out.println("Insufficient balance.");
	        }
	    }

	    public void displayAccount() {
	        System.out.println("ACCOUNT SUMMARY");
	        System.out.println("Account Number: " + accountNumber);
	        System.out.println("Holder: " + holderName);
	        System.out.println("Final Balance: Rs. "+ balance);
	    }
	}

	public class BankAccountOperations {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        
	        BankAccount account1 = new BankAccount();
	        BankAccount account2 = new BankAccount(); 

	        System.out.print("Account number: ");
	        account1.accountNumber = sc.nextInt();
	        sc.nextLine(); 

	        System.out.print("Holder: ");
	        account1.holderName = sc.nextLine();

	        System.out.print("Opening balance: ");
	        account1.balance = sc.nextDouble();

	        System.out.print("Deposit: ");
	        double depositAmt = sc.nextDouble();
	        account1.deposit(depositAmt);

	        System.out.print("Withdrawal: ");
	        double withdrawAmt = sc.nextDouble();
	        account1.withdraw(withdrawAmt);

	        account1.displayAccount();

	    }
}
