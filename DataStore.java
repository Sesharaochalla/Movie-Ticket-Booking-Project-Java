package movietickets;

import java.util.*;

public class DataStore {
    public static List<Movie> movies = new ArrayList<>();
    public static List<Booking> bookings = new ArrayList<>();

    static {
        // Movie ticket cost for each language
        Map<String, Double> cost = new HashMap<>();
        cost.put("Telugu", 110.0);
        cost.put("Hindi", 140.0);
        cost.put("English", 170.0);

        // Show timings
        List<String> times = new ArrayList<>();
        times.add("10:00AM");
        times.add("1:00PM");
        times.add("4:00PM");
        times.add("7:00PM");

        // Hyderabad locations only (5)
        List<String> locations = new ArrayList<>();
        locations.add("Banjara Hills");
        locations.add("Hitech City");
        locations.add("Miyapur");
        locations.add("Ameerpet");
        locations.add("Secunderabad");

        // Add movies with shared data
        movies.add(new Movie("Pushpa", times, cost, locations));
        movies.add(new Movie("Leo", times, cost, locations));
        movies.add(new Movie("RRR", times, cost, locations));
    }
}
