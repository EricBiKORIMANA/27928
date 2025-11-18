package S27928.q2;

import java.time.LocalDate;

public class Pilot extends Flight{
    private String pilotName;
    private String licenseNumber;
    private int experienceYears;

    public Pilot(int id, LocalDate createdDate, LocalDate updatedDate,
            String airportName, String airportCode, String location,
            String airlineName, String airlineCode, String contactEmail,
            String flightNumber, String departure, String destination, double baseFare,
            String pilotName, String licenseNumber, int experienceYears) {
        super(id, createdDate, updatedDate, airportName, airportCode, location,
                airlineName, airlineCode, contactEmail, flightNumber, departure, destination, baseFare);
        if (licenseNumber.isEmpty())
            throw new IllegalArgumentException("License number cannot be empty");
        if (experienceYears < 2)
            throw new IllegalArgumentException("Experience must be >= 2 years");
        this.pilotName = pilotName;
        this.licenseNumber = licenseNumber;
        this.experienceYears = experienceYears;
    }

    public String getPilotName() {
        return pilotName;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public int getExperienceYears() {
        return experienceYears;
    }
}
