package day_8;

import java.util.Scanner;

public class ClassAttendance {
	static Scanner sc = new Scanner(System.in);
    public static void readAttendance(double[] values) {
        for (int i = 0; i < values.length; i++) {
            double attendance = sc.nextDouble();
            
            if (attendance >= 0 && attendance <= 100) {
                values[i] = attendance;
            } else {
                System.out.print("\nInvalid percentage! Please enter a value between 0 and 100: ");
                i--; 
            }
        }
    }

    public static double calculateAverage(double[] values) {
        if (values.length == 0) return 0.0;
        
        double sum = 0.0;
        for (int i = 0; i < values.length; i++) {
            sum += values[i];
        }
        
        return sum / values.length;
    }

    public static int countShortage(double[] values, double limit) {
        int count = 0;
        for (int i = 0; i < values.length; i++) {
            if (values[i] < limit) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Number of students: ");
        int numStudents = sc.nextInt();

        while (numStudents <= 0) {
            System.out.print("Invalid input! Number of students must be greater than zero. Re-enter: ");
            numStudents = sc.nextInt();
        }

        double[] attendanceArray = new double[numStudents];
        
        System.out.print("Attendance: ");
        readAttendance(attendanceArray);

        double classAverage = calculateAverage(attendanceArray);
        
        int belowLimitCount = countShortage(attendanceArray, 75.0);

        System.out.println("CLASS ATTENDANCE");
        System.out.printf("Class Average: %.2f%%\n", classAverage);
        System.out.println("Students Below 75%: " + belowLimitCount);
    }
}
