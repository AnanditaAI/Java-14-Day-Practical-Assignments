package day_14;

import java.util.*;

class Student {
    int rollNumber;
    String name;
    int[] marks;
    int attendance;

    public Student(int rollNumber, String name, int[] marks, int attendance) {
        this.rollNumber = rollNumber;
        this.name = name;
        this.marks = marks;
        this.attendance = attendance;
    }

    public int calculateTotal() {
        int total = 0;
        for (int i = 0; i < marks.length; i++) {
            total += marks[i];
        }
        return total;
    }

    public double calculateAverage() {
        return calculateTotal() / (double) marks.length;
    }

    public String getResult() {
        if (calculateAverage() >= 40.0) {
            return "PASS";
        } else {
            return "FAIL";
        }
    }

    public String getAttendanceStatus() {
        if (attendance >= 75) {
            return "Satisfactory";
        } else {
            return "Shortage";
        }
    }

    public void displayStudentReport() {
        System.out.printf("%d %s - Total: %d, Average: %.2f, Result: %s, Attendance: %s\n",
                rollNumber, name, calculateTotal(), calculateAverage(), getResult(), getAttendanceStatus());
    }
}

public class CollegeStudentProgressManager {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Number of students: ");
        int numStudents = sc.nextInt();
        Student[] students = new Student[numStudents];
        for (int i = 0; i < numStudents; i++) {
            System.out.println("Enter details for Student " + (i + 1) + ":");
            
            System.out.print("Roll number: ");
            int roll = sc.nextInt();
            System.out.print("Name: ");
            String name = sc.next();
           
            int[] marks = new int[5];
            System.out.print("Marks (5 subjects): ");
            for (int j = 0; j < 5; j++) {
                marks[j] = sc.nextInt();
            }
            
            System.out.print("Attendance: ");
            int attendance = sc.nextInt();
            
            students[i] = new Student(roll, name, marks, attendance);
        }
        
        System.out.println("CLASS REPORT");
        for (int i = 0; i < numStudents; i++) {
            students[i].displayStudentReport();
        }
    }
}