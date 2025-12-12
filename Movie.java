package movietickets;

import java.util.*;

public class Movie {
    private String name;
    private List<String> showtimes;
    private Map<String, Double> languageCost;
    private int seatsAvailable = 30;
    private List<String> locations; 

    public Movie(String name, List<String> showtimes, Map<String, Double> languageCost, List<String> locations) {
        this.name = name;
        this.showtimes = showtimes;
        this.languageCost = languageCost;
        this.locations = locations; 
    }
    
    public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public List<String> getShowtimes() {
		return showtimes;
	}

	public void setShowtimes(List<String> showtimes) {
		this.showtimes = showtimes;
	}

	public Map<String, Double> getLanguageCost() {
		return languageCost;
	}

	public void setLanguageCost(Map<String, Double> languageCost) {
		this.languageCost = languageCost;
	}

	public int getSeatsAvailable() {
		return seatsAvailable;
	}

	public void setSeatsAvailable(int seatsAvailable) {
		this.seatsAvailable = seatsAvailable;
	}

	public List<String> getLocations() {
		return locations;
	}

	public void setLocations(List<String> locations) {
		this.locations = locations;
	}


    public synchronized void reduceSeats(int count) throws BookingException {
        if (count > seatsAvailable) throw new BookingException("Not enough seats!");
        seatsAvailable -= count;
    }

    @Override
    public String toString() {
        return "Movie: " + name +
               " | Seats Available: " + seatsAvailable +
               " | Showtimes: " + showtimes +
               " | Languages & Costs: " + languageCost +
               " | Locations: " + locations; 
    }

	
}
