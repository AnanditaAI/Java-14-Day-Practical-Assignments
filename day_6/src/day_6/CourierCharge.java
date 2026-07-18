package day_6;

import java.util.Scanner;

public class CourierCharge {
	public static double calculateCharge(double weight) {
		return weight*50.0;
	}
	
	public static double calculateCharge(double weight, double distance) {
		return (weight*50.0)+distance;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Delivery type (1 for local, 2 for outstation): " );
		int deliveryType = sc.nextInt();
		if (deliveryType !=1 && deliveryType !=2) {
			System.out.println("Invalid delivery type! Please enter 1 or 2");
			return ;
		}
		System.out.print("Weight (kg): ");
		double weight = sc.nextDouble();
		if (weight <=0) {
			System.out.println("Invalid weight! weight must be greater than zero.");
			return ;
		}
		double charge =0.0;
		double distance =0.0;
		String deliveryLabel ="";
		
		if (deliveryType == 1) {
            deliveryLabel = "Local";
            charge = calculateCharge(weight);
        }
		else if (deliveryType == 2) {
            deliveryLabel = "Outstation";
            System.out.print("Distance (km): ");
            distance = sc.nextDouble();
            
           
            if (distance <= 0) {
                System.out.println("Invalid distance! Distance must be greater than zero.");
                return;
            }
            
            charge = calculateCharge(weight, distance);
        }

        System.out.println("COURIER CHARGE");
        System.out.println("Delivery: " + deliveryLabel);
        System.out.println("Weight: " + weight + " kg");
        
       
        if (deliveryType == 2) {
            System.out.println("Distance: " + distance + " km");
        }
        
        System.out.printf("Charge: Rs. %.2f\n", charge);
		
	
	}

}
