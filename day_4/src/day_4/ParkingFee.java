package day_4;

import java.util.Scanner;

public class ParkingFee {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

        int  hours, fee = 0;

 
        System.out.print("Enter Vehicle Type: ");
        int vehicleType = sc.nextInt();

        System.out.print("Enter Parking Hours: ");
        hours = sc.nextInt();

        if (hours >= 1 && hours <= 12) {
            if (vehicleType == 1) {
                if (hours == 1) {
                    fee = 10;
                } else {
                    fee = 10 + (hours - 1) * 5;
                }

                System.out.println("PARKING FEE");
                System.out.println("Vehicle: Two-Wheeler");
                System.out.println("Hours: " + hours);
                System.out.println("Fee: Rs. " + fee);

            } else if (vehicleType == 2) {

                if (hours == 1) {
                    fee = 20;
                } else {
                    fee = 20 + (hours - 1) * 10;
                }

                System.out.println("PARKING FEE");
                System.out.println("Vehicle: Car");
                System.out.println("Hours: " + hours);
                System.out.println("Fee: Rs. " + fee);

            } else {
                System.out.println("Invalid Vehicle Type!");
            }

        } else {
            System.out.println("Parking hours should be between 1 and 12.");
        }

	}

}
