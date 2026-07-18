package day_12;

import java.util.*;

class Room {
    int roomNumber;
    String roomType;
    double dailyRate;
    boolean isAvailable;

    public Room(int roomNumber, String roomType, double dailyRate, boolean isAvailable) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.dailyRate = dailyRate;
        this.isAvailable = isAvailable;
    }

    public void bookRoom(int days) {
        if (isAvailable) {
            double totalAmount = dailyRate * days;
            this.isAvailable = false;
            
            System.out.println();
            System.out.println("BOOKING DETAILS");
            System.out.println("Room: " + roomNumber + " - " + roomType);
            System.out.println("Days: " + days);
            System.out.println("Total Amount: Rs. "+ totalAmount);
            System.out.println("Status: Booked");
        } else {
            System.out.println("Room is currently not available for booking.");
        }
    }
}

public class HotelRoomBookingObject {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Room number: ");
        int roomNumber = sc.nextInt();
        sc.nextLine(); 
        System.out.print("Room type: ");
        String roomType = sc.nextLine();
        System.out.print("Daily rate: ");
        double dailyRate = sc.nextDouble();
        System.out.print("Stay days: ");
        int stayDays = sc.nextInt();

        Room room1 = new Room(roomNumber, roomType, dailyRate, true);
        
        room1.bookRoom(stayDays);

    }
}
