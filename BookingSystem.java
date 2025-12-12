package movietickets;

import java.util.*;

public class BookingSystem implements BookingOperations {
    private Scanner sc = new Scanner(System.in);
    private AbstractPaymentProcessor payment = new CardPaymentProcessor();

    @Override
    public void viewMovies() {
        System.out.println("\n===== AVAILABLE MOVIES =====");
        for (Movie m : DataStore.movies) {
            System.out.println(m);
            System.out.println("----------------------");
        }
    }

    @Override
    public void bookTicket(String username) throws BookingException {
        System.out.print("Enter movie name: ");
        String movieName = sc.nextLine().trim();
        Movie selected = findMovie(movieName);

        System.out.println("Available Locations: " + selected.getLocations());
        System.out.print("Select location: ");
        String location = sc.nextLine().trim();
        boolean locValid = false;
        for (String loc : selected.getLocations()) {
            if (loc.equalsIgnoreCase(location)) {
                locValid = true;
                break;
            }
        }
        if (!locValid) throw new BookingException("Invalid location!");

        System.out.println("Languages: " + selected.getLanguageCost().keySet());
        System.out.print("Select language: ");
        String language = sc.nextLine().trim();
        boolean langValid = false;
        for (String lang : selected.getLanguageCost().keySet()) {
            if (lang.equalsIgnoreCase(language)) {
                langValid = true;
                break;
            }
        }
        if (!langValid) throw new BookingException("Invalid language!");

        System.out.println("Showtimes: " + selected.getShowtimes());
        System.out.print("Enter show time: ");
        String time = sc.nextLine().trim();
        boolean timeValid = false;
        for (String t : selected.getShowtimes()) {
            if (t.equalsIgnoreCase(time)) {
                timeValid = true;
                break;
            }
        }
        if (!timeValid) throw new BookingException("Invalid show time!");

        System.out.print("Enter seat count: ");
        int seats = sc.nextInt();
        sc.nextLine();
        selected.reduceSeats(seats);

        // Payment
        System.out.print("Bank Name: ");
        String bank = sc.nextLine().trim();
        System.out.print("Card Number: ");
        String card = sc.nextLine().trim();
        System.out.print("PIN: ");
        String pin = sc.nextLine().trim();

        if (payment.processPayment(bank, card, pin)) {
            Booking b = new Booking(username, selected.getName(), time, seats, language, location);
            DataStore.bookings.add(b);
            System.out.println("\nBooking Confirmed Successfully!");
        }
    }

    @Override
    public synchronized void bookTicketThread(String username, String movieName, String lang, String time, int seats, String location) throws BookingException {
        Movie selected = findMovie(movieName);

        boolean locValid = false;
        for (String loc : selected.getLocations()) {
            if (loc.equalsIgnoreCase(location)) {
                locValid = true;
                break;
            }
        }
        if (!locValid) throw new BookingException("Invalid location!");

        boolean langValid = false;
        for (String l : selected.getLanguageCost().keySet()) {
            if (l.equalsIgnoreCase(lang)) {
                langValid = true;
                break;
            }
        }
        if (!langValid) throw new BookingException("Invalid language!");

        boolean timeValid = false;
        for (String t : selected.getShowtimes()) {
            if (t.equalsIgnoreCase(time)) {
                timeValid = true;
                break;
            }
        }
        if (!timeValid) throw new BookingException("Invalid show time!");

        selected.reduceSeats(seats);
        System.out.println("Payment Successful for " + username);
        Booking b = new Booking(username, selected.getName(), time, seats, lang, location);
        DataStore.bookings.add(b);
        System.out.println("Booking Confirmed for " + username);
    }

    @Override
    public void viewBookings(String username) {
        System.out.println("\n======= Booking Details =======");
        boolean found = false;

        for (Booking b : DataStore.bookings) {
            if (username.isEmpty() || b.getUsername().equalsIgnoreCase(username)) {
                System.out.println(b);
                found = true;
            }
        }

        if (!found) System.out.println("No bookings found.");
        System.out.println("===================================");
    }

    private Movie findMovie(String name) throws BookingException {
        for (Movie m : DataStore.movies) {
            if (m.getName().equalsIgnoreCase(name)) return m;
        }
        throw new BookingException("Movie not found!");
    }
}
