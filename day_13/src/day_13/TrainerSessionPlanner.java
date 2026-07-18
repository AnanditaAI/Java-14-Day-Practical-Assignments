package day_13;

import java.util.Scanner;

class Session {
    String topic;
    String duration;
    String trainer;
    String room;

    public Session(String topic, String duration, String trainer, String room) {
        this.topic = topic;
        this.duration = duration;
        this.trainer = trainer;
        this.room = room;
    }

    public Session(String topic, String duration) {
        this(topic, duration, "Not Assigned", "TBD");
    }

    public Session(String topic) {
        this(topic, "Not Specified", "Not Assigned", "TBD");
    }

    public void displaySession() {
        System.out.println("SESSION DETAILS");
        System.out.println("Topic: " + topic);
        System.out.println("Duration: " + duration);
        System.out.println("Trainer: " + trainer);
        System.out.println("Room: " + room);
    }
}

public class TrainerSessionPlanner {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Create session with:");
        System.out.print("Topic: ");
        String topic = sc.nextLine();
        System.out.print("Duration: ");
        String duration = sc.nextLine();
        System.out.print("Trainer: ");
        String trainer = sc.nextLine();
        System.out.print("Room: ");
        String room = sc.nextLine();

        Session session1 = new Session("Java Basics"); 
        Session session2 = new Session("OOP Concepts", "3 hours"); 
        
        Session mainSession = new Session(topic, duration, trainer, room);

        mainSession.displaySession();
   }
}
