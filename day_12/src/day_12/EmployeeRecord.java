package day_12;

import java.util.*;

class Employee {
    int id;
    String name;
    String department;
    double salary;

    public Employee() {}
    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }
    
    public void display(int empIndex) {
        if (this.name == null) {
            System.out.println("Employee " + empIndex + ": Default record created");
        } else if (this.department == null) {
            System.out.printf("Employee %d: %s, Rs. %.2f\n", empIndex, name, salary);
        } else {
            System.out.printf("Employee %d: %d, %s, %s, Rs. %.2f\n", empIndex, id, name, department, salary);
        }
    }
}

public class EmployeeRecord {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Employee 2 Name: ");
        String name2 = sc.next();
        System.out.print("Employee 2 Salary: ");
        double salary2 = sc.nextDouble();
        System.out.print("Employee 3 ID: ");
        int id3 = sc.nextInt();
        System.out.print("Employee 3 Name: ");
        String name3 = sc.next();
        System.out.print("Employee 3 Department: ");
        String dept3 = sc.next();
        System.out.print("Employee 3 Salary: ");
        double salary3 = sc.nextDouble();

        Employee emp1 = new Employee();
        Employee emp2 = new Employee(name2, salary2);
        Employee emp3 = new Employee(id3, name3, dept3, salary3);

        emp1.display(1);
        emp2.display(2);
        emp3.display(3);

    }
}
