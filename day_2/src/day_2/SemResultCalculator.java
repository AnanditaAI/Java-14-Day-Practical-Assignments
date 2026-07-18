package day_2;

import java.util.Scanner;

public class SemResultCalculator {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter marks in five subjects: ");
		int m1 = sc.nextInt();
		int m2 = sc.nextInt();
		int m3 = sc.nextInt();
		int m4 = sc.nextInt();
		int m5 = sc.nextInt();
		
		int total = m1+m2+m3+m4+m5;
		double percentage = total/5.0;
		
		System.out.println("SEMESTER RESULT");
		System.out.println("Total Marks: "+total +" /500");
		System.out.println("Percentage: "+percentage);
		
		if(percentage >=40) {
			System.out.println("Result: PASS");
		}
		else {
			System.out.println("Result: FAIL");
		}
		
		
	}

}
