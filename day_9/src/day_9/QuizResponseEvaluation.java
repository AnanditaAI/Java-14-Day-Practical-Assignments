package day_9;

import java.util.Scanner;

public class QuizResponseEvaluation {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char[] answerKey = {'A', 'B', 'C', 'D', 'A', 'B', 'C', 'D', 'A', 'B'};
        char[] studentResponses = new char[10];
        
        System.out.println("Enter student responses for 10 questions (e.g., A B X D A C C X A B):");
        for (int i = 0; i < studentResponses.length; i++) {
            char response = sc.next().toUpperCase().charAt(0);
            
            if (response == 'A' || response == 'B' || response == 'C' || response == 'D' || response == 'X') {
                studentResponses[i] = response;
            } else {
                System.out.println("Invalid input detected! Please ensure you enter A, B, C, D, or X.");
                i--;
            }
        }

        int correct = 0;
        int incorrect = 0;
        int unattempted = 0;

        for (int i = 0; i < answerKey.length; i++) {
            if (studentResponses[i] == 'X') {
                unattempted++;
            } else if (studentResponses[i] == answerKey[i]) {
                correct++;
            } else {
                incorrect++;
            }
        }
        System.out.println("QUIZ RESULT");
        System.out.println("Correct Answers: " + correct);
        System.out.println("Incorrect Answers: " + incorrect);
        System.out.println("Unattempted: " + unattempted);
	}
}
