package airportmanagementsystem;

import java.util.*;

public class FlightManager {
    private static final String FILE = "flights.txt";
    private List<Flight> flights;

    public FlightManager() { flights = loadFlights(); }
    public List<Flight> getAllFlights() { return flights; }

    public boolean addFlight(Flight flight) {
        if (findById(flight.getFlightId()) != null) return false;
        flights.add(flight);
        saveFlights();
        return true;
    }

    public boolean updateFlight(Flight updated) {
        Flight old = findById(updated.getFlightId());
        if (old == null) return false;
        old.setAirline(updated.getAirline());
        old.setSource(updated.getSource());
        old.setDestination(updated.getDestination());
        old.setDepartureTime(updated.getDepartureTime());
        old.setTotalSeats(updated.getTotalSeats());
        old.setFare(updated.getFare());
        old.setStatus(updated.getStatus());
        saveFlights();
        return true;
    }

    public boolean deleteFlight(String flightId) {
        Flight f = findById(flightId);
        if (f == null) return false;
        flights.remove(f);
        saveFlights();
        return true;
    }

    public Flight findById(String flightId) {
        for (Flight f : flights) if (f.getFlightId().equalsIgnoreCase(flightId)) return f;
        return null;
    }

    public List<Flight> search(String keyword) {
        List<Flight> result = new ArrayList<Flight>();
        String key = keyword.toLowerCase();
        for (Flight f : flights) {
            if (f.getFlightId().toLowerCase().contains(key) || f.getAirline().toLowerCase().contains(key) ||
                f.getSource().toLowerCase().contains(key) || f.getDestination().toLowerCase().contains(key)) {
                result.add(f);
            }
        }
        return result;
    }

    private List<Flight> loadFlights() {
        List<Flight> list = new ArrayList<Flight>();
        for (String line : DataFile.readLines(FILE)) {
            Flight f = Flight.fromCsv(line);
            if (f != null) list.add(f);
        }
        return list;
    }

    public void saveFlights() {
        List<String> lines = new ArrayList<String>();
        for (Flight f : flights) lines.add(f.toCsv());
        DataFile.writeLines(FILE, lines);
    }
}
