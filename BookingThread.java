package movietickets;

public class BookingThread extends Thread {
    private BookingOperations system;
    private String username, movie, lang, time, location;
    private int seats;

    public BookingThread(BookingOperations system, String username, String movie, String lang, String time, int seats, String location) {
        this.system = system;
        this.username = username;
        this.movie = movie;
        this.lang = lang;
        this.time = time;
        this.seats = seats;
        this.location = location;
    }

    @Override
    public void run() {
        try {
            System.out.println("[Thread] Booking started for " + username);
            system.bookTicketThread(username, movie, lang, time, seats, location);
        } catch (BookingException e) {
            System.out.println("[Thread Error] " + e.getMessage());
        }
    }
}
