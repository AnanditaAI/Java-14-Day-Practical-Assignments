package day_10;

import java.util.Scanner;

public class StudentNameFormatter {
	public static String capitalize(String str) {
        if (str == null || str.isEmpty()) return "";
        return str.substring(0, 1).toUpperCase() + str.substring(1).toLowerCase();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("First name: ");
        String firstName = sc.nextLine();
        System.out.print("Middle name: ");
        String middleName = sc.nextLine();
        System.out.print("Last name: ");
        String lastName = sc.nextLine();

        firstName = capitalize(firstName);
        middleName = capitalize(middleName);
        lastName = capitalize(lastName);

       
        String fullName = firstName + " " + middleName + " " + lastName;
        String initials = firstName.charAt(0) + ". " + middleName.charAt(0) + ". " + lastName;
        System.out.println("\nFormatted Name: " + fullName);
        System.out.println("Initial Format: " + initials);
    }
}
