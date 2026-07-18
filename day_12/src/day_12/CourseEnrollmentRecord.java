package day_12;

	import java.util.*;

	class Enrollment {
	    String enrollmentId;
	    String learnerName;
	    String courseName;
	    double fee;
	    String paymentStatus;

	    public Enrollment(String enrollmentId, String learnerName, String courseName, double fee, String paymentStatus) {
	        this.enrollmentId = enrollmentId;
	        this.learnerName = learnerName;
	        this.courseName = courseName;
	        this.fee = fee;
	        this.paymentStatus = paymentStatus;
	    }

	    public Enrollment(String enrollmentId, String learnerName, String courseName, double fee) {
	        this(enrollmentId, learnerName, courseName, fee, "Pending");
	    }

	    public void displaySummary() {
	        System.out.println("ENROLLMENT RECORD");
	        System.out.println("ID: " + enrollmentId);
	        System.out.println("Learner: " + learnerName);
	        System.out.println("Course: " + courseName);
	        System.out.printf("Fee: Rs. %.2f\n", fee);
	        System.out.println("Payment Status: " + paymentStatus);
	    }
	}

	public class CourseEnrollmentRecord {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("Enrollment ID: ");
	        String id = sc.nextLine();
	        System.out.print("Learner: ");
	        String learner = sc.nextLine();
	        System.out.print("Course: ");
	        String course = sc.nextLine();
	        System.out.print("Fee: ");
	        double fee = sc.nextDouble();
	        
	        if (fee < 0) {
	            System.out.println("Invalid fee amount. Fee cannot be negative.");
	            return;
	        }

	        System.out.println("Payment status omitted\n");
	        Enrollment e1 = new Enrollment(id, learner, course, fee); 

	        e1.displaySummary();

	    }
	}


