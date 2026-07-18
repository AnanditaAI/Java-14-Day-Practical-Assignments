package day_11;

import java.util.Scanner;

class Student {
    int rollNumber;
    String name;
    int marks;
    int attendance;

    public void readData(int roll, String n, int m, int att) {
        this.rollNumber = roll;
        this.name = n;
        this.marks = m;
        this.attendance = att;
    }

    public String calculateResult() {
        if (marks >= 40) {
            return "PASS";
        } else {
            return "FAIL";
        }
    }
    public void displayProfile() {
        System.out.println(rollNumber + " - " + name + " - Marks: " + marks + " - Attendance: " + attendance + "% - " + calculateResult());
    }
}

  public class StudentAcademicProfile {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Number of students: ");
        int numStudents = sc.nextInt();
        Student[] students = new Student[numStudents];

        for (int i = 0; i < numStudents; i++) {
            students[i] = new Student();
            System.out.println("Enter details for Student " + (i + 1) + " (Roll, Name, Marks, Attendance):");
            
            int roll = sc.nextInt();
            String name = sc.next();
            int marks = sc.nextInt();
            int att = sc.nextInt();
            students[i].readData(roll, name, marks, att);
        }

        System.out.println("STUDENT PROFILES");
        for (int i = 0; i < numStudents; i++) {
            students[i].displayProfile();
        }
     }
  }
