package movietickets;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws BookingException {
        Scanner sc = new Scanner(System.in);
        BookingOperations system = new BookingSystem(); // using interface

        System.out.print("Enter Username: ");
        String user = sc.next();

        int choice = 0;
        do {
            System.out.println("\n===== MOVIE TICKET BOOKING SYSTEM =====");
            System.out.println("1. View Movies");
            System.out.println("2. Book Ticket");
            System.out.println("3. View Bookings");
            System.out.println("4. Simulate Parallel Booking");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> system.viewMovies();
                case 2 -> system.bookTicket(user);
                case 3 -> system.viewBookings(user); // shows only user bookings
                case 4 -> {
                    System.out.println("\n--- Simulating Parallel Bookings ---");

                    BookingThread t1 = new BookingThread(system, "Ravi", "Pushpa", "Telugu", "10:00AM", 2, "Banjara Hills");
                    BookingThread t2 = new BookingThread(system, "Kiran", "RRR", "Hindi", "1:00PM", 3, "Hitech City");
                    BookingThread t3 = new BookingThread(system, "Sita", "Leo", "English", "4:00PM", 1, "Ameerpet");

                    t1.start();
                    t2.start();
                    t3.start();

                    try {
                        t1.join();
                        t2.join();
                        t3.join();
                    } catch (InterruptedException e) {
                        System.out.println("Thread interrupted: " + e.getMessage());
                    }

                    System.out.println("\n--- All Parallel Bookings Completed ---");
                    system.viewBookings(""); // empty string shows all bookings
                }
                case 5 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}
