package movietickets;

public interface BookingOperations {
    void viewMovies();
    void bookTicket(String username) throws BookingException;
    void bookTicketThread(String username, String movie, String lang, String time, int seats, String location) throws BookingException;
    void viewBookings(String username); // only one method for viewing bookings
}
