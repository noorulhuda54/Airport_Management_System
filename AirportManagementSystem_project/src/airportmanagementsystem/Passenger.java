package airportmanagementsystem;

public class Passenger {
    private String passengerId;
    private String name;
    private String gender;
    private String phone;
    private String passportNo;

    public Passenger(String passengerId, String name, String gender, String phone, String passportNo) {
        this.passengerId = passengerId;
        this.name = name;
        this.gender = gender;
        this.phone = phone;
        this.passportNo = passportNo;
    }

    public String getPassengerId() { return passengerId; }
    public String getName() { return name; }
    public String getGender() { return gender; }
    public String getPhone() { return phone; }
    public String getPassportNo() { return passportNo; }
    public void setName(String name) { this.name = name; }
    public void setGender(String gender) { this.gender = gender; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setPassportNo(String passportNo) { this.passportNo = passportNo; }

    public String toCsv() {
        return safe(passengerId) + "," + safe(name) + "," + safe(gender) + "," + safe(phone) + "," + safe(passportNo);
    }

    public static Passenger fromCsv(String line) {
        String[] p = line.split(",", -1);
        if (p.length < 5) return null;
        return new Passenger(p[0], p[1], p[2], p[3], p[4]);
    }

    private String safe(String value) {
        return value == null ? "" : value.replace(",", " ").trim();
    }
}
