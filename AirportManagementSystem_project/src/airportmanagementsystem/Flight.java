package airportmanagementsystem;

public class Flight {
    private String flightId;
    private String airline;
    private String source;
    private String destination;
    private String departureTime;
    private int totalSeats;
    private double fare;
    private String status;

    public Flight(String flightId, String airline, String source, String destination, String departureTime, int totalSeats, double fare, String status) {
        this.flightId = flightId;
        this.airline = airline;
        this.source = source;
        this.destination = destination;
        this.departureTime = departureTime;
        this.totalSeats = totalSeats;
        this.fare = fare;
        this.status = status;
    }

    public String getFlightId() { return flightId; }
    public String getAirline() { return airline; }
    public String getSource() { return source; }
    public String getDestination() { return destination; }
    public String getDepartureTime() { return departureTime; }
    public int getTotalSeats() { return totalSeats; }
    public double getFare() { return fare; }
    public String getStatus() { return status; }
    public void setAirline(String airline) { this.airline = airline; }
    public void setSource(String source) { this.source = source; }
    public void setDestination(String destination) { this.destination = destination; }
    public void setDepartureTime(String departureTime) { this.departureTime = departureTime; }
    public void setTotalSeats(int totalSeats) { this.totalSeats = totalSeats; }
    public void setFare(double fare) { this.fare = fare; }
    public void setStatus(String status) { this.status = status; }

    public String toCsv() {
        return safe(flightId) + "," + safe(airline) + "," + safe(source) + "," + safe(destination) + "," + safe(departureTime) + "," + totalSeats + "," + fare + "," + safe(status);
    }

    public static Flight fromCsv(String line) {
        String[] p = line.split(",", -1);
        if (p.length < 8) return null;
        try {
            return new Flight(p[0], p[1], p[2], p[3], p[4], Integer.parseInt(p[5]), Double.parseDouble(p[6]), p[7]);
        } catch (Exception e) {
            return null;
        }
    }

    private String safe(String value) {
        return value == null ? "" : value.replace(",", " ").trim();
    }
}
