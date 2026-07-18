package day_10;

import java.util.Scanner;

public class CollegeEmailValidator {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("Required domain: ");
        String domain = sc.nextLine();

        int atIndex = email.indexOf('@');
        int lastAtIndex = email.lastIndexOf('@');
        boolean isValid = true;

        if (atIndex <= 0 || atIndex != lastAtIndex) {
            isValid = false;
        }
        if (isValid && email.endsWith(domain)) {
            System.out.println("EMAIL VALIDATION");
            System.out.println("Email: " + email);
            System.out.println("Status: Valid college email");
        } else {
            System.out.println("EMAIL VALIDATION");
            System.out.println("Email: " + email);
            System.out.println("Status: Invalid college email");
        }
	}
}
