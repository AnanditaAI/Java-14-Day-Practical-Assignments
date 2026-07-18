package day_3;

import java.util.Scanner;

public class TrainingFeedback {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter name:");
		String name = sc.nextLine();
		System.out.println("Enter content rating:");
		int content = sc.nextInt();
		System.out.println("Enter explanation rating:");
		int explanation = sc.nextInt();
		System.out.println("Enter practical rating:");
		int practical = sc.nextInt();
		
		int total = content + explanation+ practical;
		double average = total/3.0;
		
		System.out.println("TRAINING FEEDBACK");
		System.out.println("Content: "+content+"/5");
		System.out.println("Explanation: "+explanation+"/5");
		System.out.println("Practical: "+practical+"/5");
		System.out.printf("Average Rating: %.2f/5",average);

	}

}
