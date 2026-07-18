package day_3;

import java.util.Scanner;

public class AdmissionProfile {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter name:");
		String name = sc.nextLine();
		System.out.println("Enter roll no:");
		int rollNo = sc.nextInt();
		System.out.println("Enter programme:");
		String prog = sc.nextLine();
		System.out.println("Enter semester:");
		String sem = sc.nextLine();
		System.out.println("Enter email:");
		String email = sc.nextLine();
		System.out.println("Enter city:");
		String city = sc.nextLine();
		
		System.out.println("ADMISSION PROFILE");
		System.out.println("Name: "+name);
		System.out.println("Roll Number: "+rollNo);
		System.out.println("Programme: "+prog);
		System.out.println("Semester: "+sem);
		System.out.println("Email: "+email);
		System.out.println("City: "+city);
		
	

	}

}
