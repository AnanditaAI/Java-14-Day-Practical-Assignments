package day_10;

import java.util.Scanner;

public class TrainingFeedbackAnalyzer {
	

	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Feedback: ");
        String feedback = sc.nextLine();
        String lowerFeedback = feedback.toLowerCase();

        int vowels = 0, consonants = 0, digits = 0, spaces = 0, symbols = 0;
        for (int i = 0; i < lowerFeedback.length(); i++) {
            char ch = lowerFeedback.charAt(i);

            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                vowels++;
            } else if (ch >= 'a' && ch <= 'z') {
                consonants++;
            } else if (Character.isDigit(ch)) {
                digits++;
            } else if (Character.isWhitespace(ch)) {
                spaces++;
            } else {
                symbols++;
            }
        }
        System.out.println("TEXT ANALYSIS");
        System.out.println("Vowels: " + vowels);
        System.out.println("Consonants: " + consonants);
        System.out.println("Digits: " + digits);
        System.out.println("Spaces: " + spaces);
        System.out.println("Other Symbols: " + symbols);
	}
}
