package day_13;

import java.util.Scanner;

class Product {
 String productId;
 String name;
 double price;
 int quantity;

 public Product(String productId, String name, double price, int quantity) {
     this.productId = productId;
     this.name = name;
     this.price = price;
     this.quantity = quantity;
 }

 public double calculateTotalValue() {
     return this.price * this.quantity;
 }

 public void displayProduct() {
     System.out.println("\nPRODUCT BILL");
     System.out.println("Product: " + this.productId + " - " + this.name);
     System.out.printf("Price: Rs. %.2f\n", this.price);
     System.out.println("Quantity: " + this.quantity);
     System.out.printf("Total Value: Rs. %.2f\n", this.calculateTotalValue());
 }
}

public class ProductBilling {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
     System.out.print("Product ID: ");
     String productId = sc.nextLine();
     System.out.print("Name: ");
     String name = sc.nextLine();
     System.out.print("Price: ");
     double price = sc.nextDouble();
     while (price < 0) {
         System.out.print("Validation Error: Price cannot be negative. Re-enter Price: ");
         price = sc.nextDouble();
     }

     System.out.print("Quantity: ");
     int quantity = sc.nextInt();
     
     while (quantity <= 0) {
         System.out.print("Validation Error: Quantity must be at least 1. Re-enter Quantity: ");
         quantity = sc.nextInt();
     }

     Product product1 = new Product(productId, name, price, quantity);
     product1.displayProduct();
   
 }
}