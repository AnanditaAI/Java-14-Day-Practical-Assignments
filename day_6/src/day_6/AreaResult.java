package day_6;

import java.util.Scanner;

public class AreaResult {

	public static double area(double side) {
        return side * side;
    }

    public static double area(double length, double width) {
        return length * width;
    }
    
    public static double area(int radius) {
        return 3.14* radius * radius;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Choice (Square, Rectangle, Circle): ");
        String choice = sc.nextLine();
        double finalArea = 0.0;
        String shapeName = "";

        if (choice.equalsIgnoreCase("Square")) {
            shapeName = "Square";
            System.out.print("Side: ");
            double side = sc.nextDouble();
            
        
            if (side <= 0) {
                System.out.println("Invalid input! Side must be greater than zero.");
                return;
            }
            
            finalArea = area(side);

        } else if (choice.equalsIgnoreCase("Rectangle")) {
            shapeName = "Rectangle";
            System.out.print("Length: ");
            double length = sc.nextDouble();
            System.out.print("Width: ");
            double width = sc.nextDouble();
            
         
            if (length <= 0 || width <= 0) {
                System.out.println("Invalid input! Length and width must be greater than zero.");
                return;
            }
            
       
            finalArea = area(length, width);

        } else if (choice.equalsIgnoreCase("Circle")) {
            shapeName = "Circle";
            System.out.print("Radius: ");
            int radius = sc.nextInt();
            
       
            if (radius <= 0) {
                System.out.println("Invalid input! Radius must be greater than zero.");
                return;
            }
            
   
            finalArea = area(radius);

        } else {
            System.out.println("Invalid shape choice! Please restart and choose Square, Rectangle, or Circle.");
            return;
        }

        System.out.println("AREA RESULT");
        System.out.println("Shape: " + shapeName);
        System.out.printf("Area: %.2f square units\n", finalArea);
    }
    }
