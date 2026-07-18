package day_14;

import java.util.*;

class Learner {
    String id;
    String name;
    double courseFee;
    double amountPaid;
    int[] attendance;

    public Learner(String id, String name, double courseFee, double amountPaid, int[] attendance) {
        this.id = id;
        this.name = name;
        this.courseFee = courseFee;
        this.amountPaid = amountPaid;
        this.attendance = attendance;
    }

    public double calculatePendingFee() {
        return courseFee - amountPaid;
    }

    public double calculateAttendancePercentage() {
        int presentDays = 0;
        for (int i = 0; i < attendance.length; i++) {
            if (attendance[i] == 1) {
                presentDays++;
            }
        }
        return ((double) presentDays / attendance.length) * 100.0;
    }

    public String isCertificateEligible() {
        double pending = calculatePendingFee();
        double attendancePct = calculateAttendancePercentage();
        
        if (pending > 0 && attendancePct < 75.0) {
            return "Not Eligible (fee pending and low attendance)";
        } else if (pending > 0) {
            return "Not Eligible (fee pending)";
        } else if (attendancePct < 75.0) {
            return "Not Eligible (low attendance)";
        } else {
            return "Eligible";
        }
    }

    public void printReport() {
        System.out.println("LEARNER REPORT");
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.printf("Pending Fee: Rs. %.2f\n", calculatePendingFee());
        System.out.printf("Attendance: %.2f%%\n", calculateAttendancePercentage());
        System.out.println("Certificate Eligibility: " + isCertificateEligible());
    }
}

public class TrainingCentreFeeAndAttendanceSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Learner ID: ");
        String id = sc.nextLine();
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Course fee: ");
        double courseFee = sc.nextDouble();
        System.out.print("Amount paid: ");
        double amountPaid = sc.nextDouble();

        int[] attendance = new int[7];
        System.out.print("Attendance: ");
        for (int i = 0; i < 7; i++) {
            attendance[i] = sc.nextInt();
        }

        Learner learner1 = new Learner(id, name, courseFee, amountPaid, attendance);
        
        int[] perfectAttendance = {1, 1, 1, 1, 1, 1, 1};
        Learner learner2 = new Learner("L102", "Rahul", 15000, 15000, perfectAttendance);

        learner1.printReport();

    }
}
