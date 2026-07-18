package day_14;

import java.util.Scanner;

class Vehicle {
    String regNo;
    int type;

    public Vehicle(String regNo, int type) {
        this.regNo = regNo;
        this.type = type;
    }

    public String getTypeName() {
        if (type == 1) {
            return "Two-wheeler";
        } else if (type == 2) {
            return "Car";
        }
        return "Unknown";
    }
}

class ParkingTicket {
    Vehicle vehicle;
    int hours;
    int fee;

    public ParkingTicket(Vehicle vehicle, int hours) {
        this.vehicle = vehicle;
        this.hours = hours;
        this.fee = calculateFee();
    }

    private int calculateFee() {

        if (vehicle.type == 1) {
            return 10 + Math.max(0, hours - 1) * 5;
        } else if (vehicle.type == 2) {
            return 20 + Math.max(0, hours - 1) * 10;
        }
        return 0; 
    }

    public void printTicket(int ticketIndex) {
        System.out.printf("TICKET %d: %s, %s, %d hours, Fee Rs. %d\n", 
                ticketIndex, vehicle.regNo, vehicle.getTypeName(), hours, fee);
    }
}

public class UniversityParkingTicketSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Number of vehicles: ");
        int numVehicles = sc.nextInt();
        sc.nextLine(); 
        ParkingTicket[] tickets = new ParkingTicket[numVehicles];
        int totalRevenue = 0;
        for (int i = 0; i < numVehicles; i++) {
            System.out.print("Vehicle " + (i + 1) + ": ");
            String input = sc.nextLine();

            String[] parts = input.split(",");
            if (parts.length == 3) {
                String regNo = parts[0].trim();
                
                int type = Integer.parseInt(parts[1].replaceAll("[^0-9]", ""));
                int hours = Integer.parseInt(parts[2].replaceAll("[^0-9]", ""));

                Vehicle vehicle = new Vehicle(regNo, type);
                tickets[i] = new ParkingTicket(vehicle, hours);
                
                totalRevenue += tickets[i].fee;
            } else {
                System.out.println("Invalid input format. Expected format: RegNo, Type X, Y hours");
                i--;
            }
        }

        for (int i = 0; i < numVehicles; i++) {
            if (tickets[i] != null) {
                tickets[i].printTicket(i + 1);
            }
        }        
        System.out.println("Total Revenue: Rs. " + totalRevenue);
   }
}