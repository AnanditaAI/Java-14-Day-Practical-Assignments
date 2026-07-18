package day_11;

import java.util.*;

class Book {
    String bookId;
    String title;
    String author;
    boolean isIssued = false;

    public void issueBook() {
        if (isIssued) {
            System.out.println("Error: Book is already issued.");
        } else {
            isIssued = true;
            System.out.println("Book issued successfully.");
        }
    }

    public void returnBook() {
        if (!isIssued) {
            System.out.println("Error: Book is already available.");
        } else {
            isIssued = false;
            System.out.println("Book returned successfully.");
        }
    }

    public void displayBook() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.print("Book Status: ");
        if (isIssued) {
            System.out.println("Issued");
        } else {
            System.out.println("Available");
        }
    }

    public void displayStatus() {
        if (isIssued) {
            System.out.println("Book Status: Issued");
        } else {
            System.out.println("Book Status: Available");
        }
    }
}

public class LibraryBookStatus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Book book1 = new Book();
        Book book2 = new Book(); 
        
        System.out.print("Book ID: ");
        book1.bookId = sc.nextLine();
        System.out.print("Title: ");
        book1.title = sc.nextLine();
        System.out.print("Author: ");
        book1.author = sc.nextLine();
        System.out.print("Choice: ");
        String choice = sc.nextLine();

        book1.issueBook();
        book1.displayStatus();
        
        book1.returnBook();
        book1.displayStatus();
   }
}
