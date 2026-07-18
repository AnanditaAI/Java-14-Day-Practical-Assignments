package day_6;

import java.util.Scanner;

public class ElectricityEstimate {
	static final double RATE_PER_UNIT = 6.0;

    public static double calculateBill(int units) {
        return units * RATE_PER_UNIT;
    }

    public static double calculateBill(int units, double equipmentCharge) {
        return (units * RATE_PER_UNIT) + equipmentCharge;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Consumer type (Room or Laboratory): ");
        String consumerType = sc.nextLine();

        if (consumerType.equalsIgnoreCase("Room")) {
            System.out.print("Units: ");
            int units = sc.nextInt();

            if (units < 0) {
                System.out.println("Invalid input! Units cannot be negative.");
                return;
            }

            double totalCost = calculateBill(units);
            double energyCharge = units * RATE_PER_UNIT;

            System.out.println("ELECTRICITY ESTIMATE");
            System.out.println("Type: Room");
            System.out.printf("Energy Charge: Rs. %.2f\n", energyCharge);
            System.out.printf("Total Cost: Rs. %.2f\n", totalCost);

        } else if (consumerType.equalsIgnoreCase("Laboratory")) {
            System.out.print("Units: ");
            int units = sc.nextInt();
            
            System.out.print("Fixed equipment charge: ");
            double equipmentCharge = sc.nextDouble();
            
            if (units < 0 || equipmentCharge < 0) {
                System.out.println("Invalid input! Values cannot be negative.");
                return;
            }

            double totalCost = calculateBill(units, equipmentCharge);
            double energyCharge = units * RATE_PER_UNIT;
            
            System.out.println("ELECTRICITY ESTIMATE");
            System.out.println("Type: Laboratory");
            System.out.printf("Energy Charge: Rs. %.2f\n", energyCharge);
            System.out.printf("Equipment Charge: Rs. %.2f\n", equipmentCharge);
            System.out.printf("Total Cost: Rs. %.2f\n", totalCost);

        } else {
            System.out.println("Invalid consumer type! Please run again and enter Room or Laboratory.");
        }
    }
}
