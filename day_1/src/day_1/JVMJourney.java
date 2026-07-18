package day_1;

import java.util.Scanner;

public class JVMJourney {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter student name: ");
		String name = sc.nextLine();
		
		String stage1 = "1. Java Source Code(.java)";
		String stage2 = "2. Java Compiler (javac)";
		String stage3 = "3. Bytecode (.class)";
		String stage4 = "4. Class Loader";
		String stage5 = "5. JVM Execution Engine";
		String stage6 = "6. Machine Output";
		
		System.out.println("JVM EXECUTION JOURNEY");
		System.out.println("Student: "+name);
		System.out.println(stage1);
		System.out.println(stage2);
		System.out.println(stage3);
		System.out.println(stage4);
		System.out.println(stage5);
		System.out.println(stage6);
		
		
	}

}
