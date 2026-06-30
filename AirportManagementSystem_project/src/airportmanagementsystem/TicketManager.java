package airportmanagementsystem;

import java.text.SimpleDateFormat;
import java.util.*;

public class TicketManager {
    private static final String FILE = "tickets.txt";
    private List<Ticket> tickets;

    public TicketManager() { tickets = loadTickets(); }
    public List<Ticket> getAllTickets() { return tickets; }

    public String generateTicketId() {
        return "T" + String.format("%04d", tickets.size() + 1);
    }

    public boolean bookTicket(Ticket ticket) {
        if (findById(ticket.getTicketId()) != null) return false;
        if (isSeatBooked(ticket.getFlightId(), ticket.getSeatNo())) return false;
        tickets.add(ticket);
        saveTickets();
        return true;
    }

    public boolean cancelTicket(String ticketId) {
        Ticket t = findById(ticketId);
        if (t == null) return false;
        t.setStatus("Cancelled");
        saveTickets();
        return true;
    }

    public Ticket findById(String ticketId) {
        for (Ticket t : tickets) if (t.getTicketId().equalsIgnoreCase(ticketId)) return t;
        return null;
    }

    public boolean isSeatBooked(String flightId, String seatNo) {
        for (Ticket t : tickets) {
            if (t.getFlightId().equalsIgnoreCase(flightId) && t.getSeatNo().equalsIgnoreCase(seatNo) && t.getStatus().equalsIgnoreCase("Booked")) {
                return true;
            }
        }
        return false;
    }

    public int countBookedForFlight(String flightId) {
        int count = 0;
        for (Ticket t : tickets) if (t.getFlightId().equalsIgnoreCase(flightId) && t.getStatus().equalsIgnoreCase("Booked")) count++;
        return count;
    }

    public int countCancelled() {
        int count = 0;
        for (Ticket t : tickets) if (t.getStatus().equalsIgnoreCase("Cancelled")) count++;
        return count;
    }

    public static String today() {
        return new SimpleDateFormat("yyyy-MM-dd").format(new Date());
    }

    private List<Ticket> loadTickets() {
        List<Ticket> list = new ArrayList<Ticket>();
        for (String line : DataFile.readLines(FILE)) {
            Ticket t = Ticket.fromCsv(line);
            if (t != null) list.add(t);
        }
        return list;
    }

    public void saveTickets() {
        List<String> lines = new ArrayList<String>();
        for (Ticket t : tickets) lines.add(t.toCsv());
        DataFile.writeLines(FILE, lines);
    }
}
