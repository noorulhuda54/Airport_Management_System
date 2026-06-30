package airportmanagementsystem;

import java.util.*;

public class PassengerManager {
    private static final String FILE = "passengers.txt";
    private List<Passenger> passengers;

    public PassengerManager() { passengers = loadPassengers(); }
    public List<Passenger> getAllPassengers() { return passengers; }

    public boolean addPassenger(Passenger passenger) {
        if (findById(passenger.getPassengerId()) != null) return false;
        passengers.add(passenger);
        savePassengers();
        return true;
    }

    public boolean updatePassenger(Passenger updated) {
        Passenger old = findById(updated.getPassengerId());
        if (old == null) return false;
        old.setName(updated.getName());
        old.setGender(updated.getGender());
        old.setPhone(updated.getPhone());
        old.setPassportNo(updated.getPassportNo());
        savePassengers();
        return true;
    }

    public boolean deletePassenger(String passengerId) {
        Passenger p = findById(passengerId);
        if (p == null) return false;
        passengers.remove(p);
        savePassengers();
        return true;
    }

    public Passenger findById(String passengerId) {
        for (Passenger p : passengers) if (p.getPassengerId().equalsIgnoreCase(passengerId)) return p;
        return null;
    }

    public List<Passenger> search(String keyword) {
        List<Passenger> result = new ArrayList<Passenger>();
        String key = keyword.toLowerCase();
        for (Passenger p : passengers) {
            if (p.getPassengerId().toLowerCase().contains(key) || p.getName().toLowerCase().contains(key) || p.getPassportNo().toLowerCase().contains(key)) {
                result.add(p);
            }
        }
        return result;
    }

    private List<Passenger> loadPassengers() {
        List<Passenger> list = new ArrayList<Passenger>();
        for (String line : DataFile.readLines(FILE)) {
            Passenger p = Passenger.fromCsv(line);
            if (p != null) list.add(p);
        }
        return list;
    }

    public void savePassengers() {
        List<String> lines = new ArrayList<String>();
        for (Passenger p : passengers) lines.add(p.toCsv());
        DataFile.writeLines(FILE, lines);
    }
}
