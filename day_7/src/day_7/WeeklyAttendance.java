package day_7;

import java.util.Scanner;

public class WeeklyAttendance {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] attendance = new int[7];
        System.out.print("Attendance for 7 days: ");
        for (int i = 0; i < 7; i++) {
            int status = sc.nextInt();
            
            if (status == 0 || status == 1) {
                attendance[i] = status;
            } else {
                System.out.print("Invalid input! Only 0 or 1 is allowed. Re-enter for remaining days: ");
                i--;
            }
        }

        int presentDays = 0;
        for (int i = 0; i < attendance.length; i++) {
            if (attendance[i] == 1) {
                presentDays++;
            }
        }

        int absentDays = 7 - presentDays;
        double attendancePercentage = ((double) presentDays / 7.0) * 100;

        System.out.println("WEEKLY ATTENDANCE");
        System.out.println("Present Days: " + presentDays);
        System.out.println("Absent Days: " + absentDays);
        System.out.printf("Attendance: %.2f%%\n", attendancePercentage);
	}
}
