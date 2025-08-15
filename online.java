package com;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class online {
	    static Scanner scanner = new Scanner(System.in);
	    static Map<String, String> users = new HashMap<>();
	    static List<Reservation> reservations = new ArrayList<>();
	    
	    public static void main(String[] args) {
	        // Sample user
	        users.put("user1", "pass1");

	        System.out.println("Welcome to Online Reservation System");

	        // Login Form
	        if (login()) {
	            boolean exit = false;
	            while (!exit) {
	                System.out.println("\n1. Make Reservation\n2. Cancel Reservation\n3. View Reservations\n4. Exit");
	                int choice = scanner.nextInt();
	                scanner.nextLine(); // consume newline

	                switch (choice) {
	                    case 1: makeReservation(); break;
	                    case 2: cancelReservation(); break;
	                    case 3: viewReservations(); break;
	                    case 4: exit = true; break;
	                    default: System.out.println("Invalid choice.");
	                }
	            }
	        } else {
	            System.out.println("Login failed. Exiting.");
	        }
	    }

	    static boolean login() {
	        System.out.print("Enter username: ");
	        String username = scanner.nextLine();
	        System.out.print("Enter password: ");
	        String password = scanner.nextLine();

	        return users.containsKey(username) && users.get(username).equals(password);
	    }

	    static void makeReservation() {
	        System.out.print("Enter name: ");
	        String name = scanner.nextLine();
	        System.out.print("Enter source: ");
	        String source = scanner.nextLine();
	        System.out.print("Enter destination: ");
	        String destination = scanner.nextLine();
	        System.out.print("Enter journey date: ");
	        String date = scanner.nextLine();

	         Reservation res = new Reservation(name, source, destination, date);
	        reservations.add(res);

	        System.out.println("Reservation made successfully. Your PNR: " + res.pnr);
	    }

	    static void cancelReservation() {
	        System.out.print("Enter your PNR to cancel: ");
	        String pnr = scanner.nextLine();

	        Iterator<Reservation> iterator = reservations.iterator();
	        boolean found = false;
	        while (iterator.hasNext()) {
	            Reservation r = iterator.next();
	            if (r.pnr.equals(pnr)) {
	                iterator.remove();
	                found = true;
	                System.out.println("Reservation cancelled successfully.");
	                break;
	            }
	        }
	        if (!found) {
	            System.out.println("PNR not found.");
	        }
	    }

	    static void viewReservations() {
	        if (reservations.isEmpty()) {
	            System.out.println("No reservations found.");
	        } else {
	            System.out.println("Current Reservations:");
	            for (Reservation r : reservations) {
	                System.out.println(r);
	            }
	        }
	    }
	}

	class Reservation {
	    String name, source, destination, date;
	    String pnr;
	    static int counter = 1000;

	    Reservation(String name, String source, String destination, String date) {
	        this.name = name;
	        this.source = source;
	        this.destination = destination;
	        this.date = date;
	        this.pnr = "PNR" + (counter++);
	    }

	    public String toString() {
	        return "PNR: " + pnr + ", Name: " + name + ", From: " + source + ", To: " + destination + ", Date: " + date;
	    }
	}

