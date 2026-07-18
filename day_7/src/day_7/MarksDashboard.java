package day_7;

import java.util.Scanner;

public class MarksDashboard {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] marks = new int[5];
        System.out.print("Marks: ");
        
        for (int i = 0; i < marks.length; i++) {
            int inputMark = sc.nextInt();

            if (inputMark >= 0 && inputMark <= 100) {
                marks[i] = inputMark;
            } else {
                System.out.print("\nInvalid mark! Please enter a value between 0 and 100: ");
                i--;
            }
        }

        int total = 0;
        int passedSubjects = 0;
        int failedSubjects = 0;

        for (int i = 0; i < marks.length; i++) {
            total += marks[i];

            if (marks[i] >= 40) {
                passedSubjects++;
            } else {
                failedSubjects++;
            }
        }

        double average = (double) total / marks.length;


        System.out.println("MARKS DASHBOARD");
        System.out.println("Total: " + total);
        System.out.printf("Average: %.2f\n", average);
        System.out.println("Passed Subjects: " + passedSubjects);
        System.out.println("Failed Subjects: " + failedSubjects);
	}
}
