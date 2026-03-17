package com.mycompany.scd.a2;
import java.util.*;

// Base Class
class Person {
    private int id;
    private String name;
    private String email;

    public Person(int id, String name, String email) {
        this.id = id;
        this.name = name;
        setEmail(email);
    }

    public int getId() { return id; }

    public void setEmail(String email) {
        if(email.contains("@"))
            this.email = email;
        else
            System.out.println("Invalid Email!");
    }
}

// Student
class Student extends Person {
    public Student(int id, String name, String email, String program, int semester) {
        super(id, name, email);
    }
}

// Staff
class Staff extends Person {
    public Staff(int id, String name, String email, String department) {
        super(id, name, email);
    }
}

// Abstract Ticket
abstract class Ticket {
    protected int ticketId;
    protected String status;

    public Ticket(int id) {
        this.ticketId = id;
        this.status = "New";
    }

    public abstract double priorityScore();

    public int getTicketId() { return ticketId; }
    public String getStatus() { return status; }

    public void setStatus(String status) {
        this.status = status;
    }
}

// Maintenance
class MaintenanceTicket extends Ticket {
    public MaintenanceTicket(int id) {
        super(id);
    }

    public double priorityScore() {
        return 5.0;
    }
}

// Cleaning
class CleaningTicket extends Ticket {
    public CleaningTicket(int id) {
        super(id);
    }

    public double priorityScore() {
        return 10.0;
    }
}

// MAIN CLASS
public class Main {

    public static void main(String[] args) {

        System.out.println("Program Started 💀");

        // Demo data (NO Scanner)
        ArrayList<Person> persons = new ArrayList<>();
        ArrayList<Ticket> tickets = new ArrayList<>();

        // Add sample data
        persons.add(new Student(1, "Ali", "ali@gmail.com", "CS", 3));
        persons.add(new Staff(2, "Sara", "sara@gmail.com", "IT"));

        tickets.add(new MaintenanceTicket(101));
        tickets.add(new CleaningTicket(102));

        // Display tickets
        for(Ticket t : tickets) {
            System.out.println("Ticket ID: " + t.getTicketId() +
                               " Status: " + t.getStatus() +
                               " Priority: " + t.priorityScore());
        }

        // Update status
        tickets.get(0).setStatus("Assigned");

        System.out.println("\nAfter Update:");
        for(Ticket t : tickets) {
            System.out.println("Ticket ID: " + t.getTicketId() +
                               " Status: " + t.getStatus());
        }
    }
}