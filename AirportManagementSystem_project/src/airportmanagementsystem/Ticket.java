package airportmanagementsystem;

public class Ticket {
    private String ticketId;
    private String flightId;
    private String passengerId;
    private String seatNo;
    private String bookingDate;
    private String status;

    public Ticket(String ticketId, String flightId, String passengerId, String seatNo, String bookingDate, String status) {
        this.ticketId = ticketId;
        this.flightId = flightId;
        this.passengerId = passengerId;
        this.seatNo = seatNo;
        this.bookingDate = bookingDate;
        this.status = status;
    }

    public String getTicketId() { return ticketId; }
    public String getFlightId() { return flightId; }
    public String getPassengerId() { return passengerId; }
    public String getSeatNo() { return seatNo; }
    public String getBookingDate() { return bookingDate; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String toCsv() {
        return safe(ticketId) + "," + safe(flightId) + "," + safe(passengerId) + "," + safe(seatNo) + "," + safe(bookingDate) + "," + safe(status);
    }

    public static Ticket fromCsv(String line) {
        String[] p = line.split(",", -1);
        if (p.length < 6) return null;
        return new Ticket(p[0], p[1], p[2], p[3], p[4], p[5]);
    }

    private String safe(String value) {
        return value == null ? "" : value.replace(",", " ").trim();
    }
}
