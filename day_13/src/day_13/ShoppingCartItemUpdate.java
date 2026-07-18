package day_13;

import java.util.Scanner;

class CartItem {
    String itemName;
    double unitPrice;
    int quantity;

    public CartItem(String itemName, double unitPrice, int quantity) {
        this.itemName = itemName;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
    }

    public CartItem updateQuantity(int quantity) {
        if (quantity >= 0) {
            this.quantity = quantity;
        } else {
            System.out.println("Quantity cannot be negative.");
        }
        return this;
    }

    public double calculateAmount() {
        return this.unitPrice * this.quantity;
    }
}

public class ShoppingCartItemUpdate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Item: ");
        String itemName = sc.nextLine();
        System.out.print("Unit price: ");
        double unitPrice = sc.nextDouble();
        System.out.print("Initial quantity: ");
        int initialQty = sc.nextInt();
        System.out.print("Updated quantity: ");
        int updatedQty = sc.nextInt();

        if (unitPrice < 0 || initialQty < 0 || updatedQty < 0) {
            System.out.println("Values must be non-negative.");
            return;
        }

        CartItem item = new CartItem(itemName, unitPrice, initialQty);

        double finalAmount = item.updateQuantity(updatedQty).calculateAmount();

        System.out.println();
        System.out.println("CART ITEM");
        System.out.println("Item: " + item.itemName);
        System.out.printf("Unit Price: Rs. %.2f\n", item.unitPrice);
        System.out.println("Updated Quantity: " + item.quantity);
        System.out.printf("Current Total: Rs. %.2f\n", finalAmount);

    }
}