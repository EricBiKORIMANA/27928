package S27928.q2;

import java.time.LocalDate;

public class Airline extends Airport{
    private String airlineName;
    private String airlineCode;
    private String contactEmail;

    public Airline(int id, LocalDate createdDate, LocalDate updatedDate,
            String airportName, String airportCode, String location,
            String airlineName, String airlineCode, String contactEmail) {
        super(id, createdDate, updatedDate, airportName, airportCode, location);
        if (!airlineCode.matches("[A-Za-z]{2,4}"))
            throw new IllegalArgumentException("Airline code must be 2-4 letters");
        if (!contactEmail.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$"))
            throw new IllegalArgumentException("Invalid email format");
        this.airlineName = airlineName;
        this.airlineCode = airlineCode;
        this.contactEmail = contactEmail;
    }

    public String getAirlineName() {
        return airlineName;
    }

    public String getAirlineCode() {
        return airlineCode;
    }

    public String getContactEmail() {
        return contactEmail;
    }
}