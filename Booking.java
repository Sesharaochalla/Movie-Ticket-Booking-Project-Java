package movietickets;

public class Booking {
    private String username, movie, time, language, location; // added location
    private int seats;

    public Booking(String username, String movie, String time, int seats, String language, String location) {
        this.username = username;
        this.movie = movie;
        this.time = time;
        this.seats = seats;
        this.language = language;
        this.location = location; // store location
    }

    public String getUsername() { return username; }

    @Override
    public String toString() {
        return username + " booked " + seats + " seat(s) for " + movie +
               " (" + language + ") at " + time + " | Location: " + location;
    }
}
