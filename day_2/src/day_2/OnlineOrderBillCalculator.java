package day_2;

import java.util.Scanner;

public class OnlineOrderBillCalculator {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter item price:");
		int price = sc.nextInt();
		System.out.println("Enter quantity:");
		int quantity = sc.nextInt();
		System.out.println("Delivery charge:");
		int deliveryCharge = sc.nextInt();
		System.out.println("Discount Percentage:");
		int discount = sc.nextInt();
		
		int subtotal = price*quantity;
		int discountAmt = subtotal*discount/100;
		int finalAmt= subtotal - discountAmt + deliveryCharge;
		
		System.out.println("ORDER BILL");
		System.out.println("Subtotal: Rs. "+subtotal);
		System.out.println("Discount: Rs. "+discountAmt);
		System.out.println("Delivery Charge: Rs. "+deliveryCharge);
		System.out.println("Final Payable Amount: Rs. "+finalAmt);
		

	}

}
