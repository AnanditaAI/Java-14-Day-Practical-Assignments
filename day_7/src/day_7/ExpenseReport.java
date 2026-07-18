package day_7;

import java.util.Scanner;

public class ExpenseReport {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] expenses = new double[7];
        System.out.print("Expenses: ");

        for (int i = 0; i < expenses.length; i++) {
            double expense = sc.nextDouble();
       
            if (expense >= 0) {
                expenses[i] = expense;
            } else {
                System.out.print("\nInvalid expense! Cannot be negative. Re-enter for this day: ");
                i--;
            }
        }

        System.out.print("Daily budget limit: ");
        double budgetLimit = sc.nextDouble();
        
        while (budgetLimit < 0) {
            System.out.print("Invalid budget! Cannot be negative. Re-enter: ");
            budgetLimit = sc.nextDouble();
        }

        double totalSpending = 0.0;
        int daysAboveBudget = 0;
        
        for (int i = 0; i < expenses.length; i++) {
            totalSpending += expenses[i];
        
            if (expenses[i] > budgetLimit) {
                daysAboveBudget++;
            }
        }

        double averageDailySpending = totalSpending / expenses.length;

        System.out.println("EXPENSE REPORT");
        System.out.printf("Total Spending: Rs. %.2f\n", totalSpending);
        System.out.printf("Average Daily Spending: Rs. %.2f\n", averageDailySpending);
        System.out.println("Days Above Budget: " + daysAboveBudget);
	}
}
