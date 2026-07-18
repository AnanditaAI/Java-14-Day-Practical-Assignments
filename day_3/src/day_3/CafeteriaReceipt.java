package day_3;

import java.util.Scanner;

public class CafeteriaReceipt {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter item name:");
		String name = sc.nextLine();
		System.out.println("Enter unit price:");
		int price = sc.nextInt();
		System.out.println("Enter quantity:");
		int quantity = sc.nextInt();
		System.out.println("GST rate:");
		int gst = sc.nextInt();
		
		double subtotal = price*quantity;
		double GST = subtotal*gst/100;
		double grandTotal = subtotal + GST;
		
		System.out.println("CAFETERIA RECEIPT");
		System.out.println("Item: "+name);
		System.out.println("Subtotal: Rs. "+subtotal);
		System.out.println("GST: Rs. "+GST);
		System.out.println("Grand Total: Rs. "+grandTotal);
		
		

	}

}
