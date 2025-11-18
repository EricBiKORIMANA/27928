package S27928.q2;

import java.time.LocalDate;

public class Passenger extends CabinCrew{
    private String passengerName;
    private int age;
    private String gender;
    private String contact;

    public Passenger(int id, LocalDate createdDate, LocalDate updatedDate,
            String airportName, String airportCode, String location,
            String airlineName, String airlineCode, String contactEmail,
            String flightNumber, String departure, String destination, double baseFare,
            String pilotName, String licenseNumber, int experienceYears,
            String crewName, String role, String shift,
            String passengerName, int age, String gender, String contact) {
        super(id, createdDate, updatedDate, airportName, airportCode, location,
                airlineName, airlineCode, contactEmail, flightNumber, departure, destination, baseFare,
                pilotName, licenseNumber, experienceYears, crewName, role, shift);
        if (age <= 0)
            throw new IllegalArgumentException("Age must be > 0");
        if (!gender.equals("Male") && !gender.equals("Female") && !gender.equals("Other"))
            throw new IllegalArgumentException("Invalid gender");
        this.passengerName = passengerName;
        this.age = age;
        this.gender = gender;
        this.contact = contact;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public int getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }

    public String getContact() {
        return contact;
    }
}