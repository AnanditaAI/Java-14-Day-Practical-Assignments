package day_8;

import java.util.Scanner;

public class SalesPerformance {
	static Scanner sc = new Scanner(System.in);
    public static void readSales(double[] sales) {
        System.out.print("Monthly sales: ");
        for (int i = 0; i < sales.length; i++) {
            double saleAmount = sc.nextDouble();
            
            if (saleAmount >= 0) {
                sales[i] = saleAmount;
            } else {
                System.out.print("\nInvalid amount! Sales cannot be negative. Re-enter for this month: ");
                i--;
            }
        }
    }

    public static double calculateTotal(double[] sales) {
        double total = 0;
        for (int i = 0; i < sales.length; i++) {
            total += sales[i];
        }
        return total;
    }

    public static double calculateAverage(double[] sales) {
        if (sales.length == 0) return 0;
        double total = calculateTotal(sales); 
        return total / sales.length;
    }

    public static int countTargetMonths(double[] sales, double target) {
        int count = 0;
        for (int i = 0; i < sales.length; i++) {
            if (sales[i] >= target) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        double[] monthlySales = new double[12];
        readSales(monthlySales);
        System.out.print("Target: ");
        double target = sc.nextDouble();
        while(target < 0) {
            System.out.print("Invalid target! Target cannot be negative. Re-enter: ");
            target = sc.nextDouble();
        }
        
        double annualSales = calculateTotal(monthlySales);
        double averageSales = calculateAverage(monthlySales);
        int targetMonths = countTargetMonths(monthlySales, target);

        System.out.println("SALES PERFORMANCE");
        System.out.printf("Annual Sales: Rs. %.2f\n", annualSales);
        System.out.printf("Average Monthly Sales: Rs. %.2f\n", averageSales);
        System.out.println("Months Achieving Target: " + targetMonths);
    }
}
