package day_1;

import java.util.Scanner;

public class LabReadinessChecker {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter student name:");
		String name = sc.nextLine();
		System.out.println("Enter laboratory name:");
		String lab = sc.nextLine();
		
		
		System.out.println("JAVA LAB READINESS CHECk");
		System.out.println("Student Name: " +name);
		System.out.println("Laboratory: "+lab);
		System.out.println("Status: Java environment is ready");
		System.out.println("Compile: javac LabReadinessChecker.java");
		System.out.println("Run: java LabReadinessChecker");
		

	}

}
