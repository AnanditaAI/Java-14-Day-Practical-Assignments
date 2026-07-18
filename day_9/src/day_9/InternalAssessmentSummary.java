package day_9;

import java.util.Scanner;

public class InternalAssessmentSummary {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] marks = new int[5][3];
        System.out.println("Marks for 5 students, 3 assessments each:");
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 3; j++) {
                int mark = sc.nextInt();
                
                if (mark >= 0 && mark <= 100) {
                    marks[i][j] = mark;
                } else {
                    System.out.print("\nInvalid mark! Please enter a value between 0 and 100: ");
                    j--; 
                }
            }
        }

        System.out.println(); 
        for (int i = 0; i < 5; i++) {
            int total = 0;

            for (int j = 0; j < 3; j++) {
                total += marks[i][j];
            }

            double average = (double) total / 3.0;
            System.out.printf("Student %d: Total %d, Average %.2f\n", (i + 1), total, average);
        }
	}
}
