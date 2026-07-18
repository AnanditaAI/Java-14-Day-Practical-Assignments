package day_8;

import java.util.Scanner;

public class TaxAdjustedArray {
    public static double[] addTax(double[] prices, double taxRate) {
        double[] adjustedPrices = new double[prices.length];
        for (int i = 0; i < prices.length; i++) {
            adjustedPrices[i] = prices[i] + (prices[i] * (taxRate / 100.0));
        }
        return adjustedPrices;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Number of items: ");
        int numItems = sc.nextInt();

        while (numItems <= 0) {
            System.out.print("Invalid input! Number of items must be greater than zero. Re-enter: ");
            numItems = sc.nextInt();
        }

        double[] originalPrices = new double[numItems];
        System.out.print("Prices: ");
        
        for (int i = 0; i < numItems; i++) {
            double price = sc.nextDouble();
            
            if (price >= 0) {
                originalPrices[i] = price;
            } else {
                System.out.print("\nInvalid price! Price cannot be negative. Re-enter for this item: ");
                i--;
            }
        }

        System.out.print("GST percentage: ");
        double gstPercentage = sc.nextDouble();

        while (gstPercentage < 0) {
            System.out.print("Invalid GST percentage! Cannot be negative. Re-enter: ");
            gstPercentage = sc.nextDouble();
        }
        double[] adjustedPrices = addTax(originalPrices, gstPercentage);
        System.out.println();
        System.out.print("ORIGINAL PRICES: ");
        for (int i = 0; i < originalPrices.length; i++) {
            System.out.printf("%.2f ", originalPrices[i]);
        }
        System.out.println();
        System.out.print("GST-ADJUSTED PRICES: ");
        for (int i = 0; i < adjustedPrices.length; i++) {
            System.out.printf("%.2f ", adjustedPrices[i]);
        }
        System.out.println();
    }
}
