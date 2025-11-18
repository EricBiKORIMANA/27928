package S27928.q2;

import java.time.LocalDate;

public class Ticket extends Payment{
    private String ticketNumber;
    private LocalDate issueDate;


    public Ticket(int id, LocalDate createDate, LocalDate updateDate, String airportName, String code, String location,
            String airlineName, String airlineCode, String contactEmail, String flightNumber, String departure,
            String destination, double baseFare, String pilotName, String licenseNumber, int experienceYears,
            String crewName, String role, String shift, String passangerName, int age, String gender, String contant,
            LocalDate bookingDate, String seatNumber, String travelClass, LocalDate paymentDate, String paymentMethod,
            double amountPaid, String ticketNumber, LocalDate issueDate) {
        super(id, createDate, updateDate, airportName, code, location, airlineName, airlineCode, contactEmail,
                flightNumber, departure, destination, baseFare, pilotName, licenseNumber, experienceYears, crewName,
                role, shift, passangerName, age, gender, contant, bookingDate, seatNumber, travelClass, paymentDate,
                paymentMethod, amountPaid);
        this.ticketNumber = ticketNumber;
        this.issueDate = issueDate;
    }


    


    public String getTicketNumber() {
        return ticketNumber;
    }





    public void setTicketNumber(String ticketNumber) {
        this.ticketNumber = ticketNumber;
    }





    public LocalDate getIssueDate() {
        return issueDate;
    }





    public void setIssueDate(LocalDate issueDate) {
        this.issueDate = issueDate;
    }





    public double calculateFare() {
        double taxes = getBaseFare() * 0.15; // 15% tax
        double classMultiplier = 1.0;
        
        switch (getTravelClass()) {
            case "Business": classMultiplier = 2.0; break;
            case "First": classMultiplier = 3.0; break;
        }
        
        double discount = 0;
        if (getAge() < 12) discount = getBaseFare() * 0.25; // 25% child discount
        if (getAge() > 60) discount = getBaseFare() * 0.10; // 10% senior discount
        
        return (getBaseFare() * classMultiplier) + taxes - discount;
    }

    public void displayTicket() {
        System.out.println("\n========== FLIGHT TICKET ==========");
        System.out.println("Ticket Number: " + ticketNumber);
        System.out.println("Issue Date: " + issueDate);
        System.out.println("\n--- Airport Information ---");
        System.out.println("Airport: " + getAirportName());
        System.out.println("Code: " + getCode());
        System.out.println("Location: " + getLocation());
        System.out.println("\n--- Airline Information ---");
        System.out.println("Airline: " + getAirlineName());
        System.out.println("Code: " + getAirlineCode());
        System.out.println("Contact: " + getContactEmail());
        System.out.println("\n--- Flight Details ---");
        System.out.println("Flight Number: " + getFlightNumber());
        System.out.println("From: " + getDeparture());
        System.out.println("To: " + getDestination());
        System.out.println("Base Fare: $" + getBaseFare());
        System.out.println("\n--- Crew Information ---");
        System.out.println("Pilot: " + getPilotName());
        System.out.println("License: " + getLicenseNumber());
        System.out.println("Experience: " + getExperienceYears() + " years");
        System.out.println("Cabin Crew: " + getCrewName());
        System.out.println("Role: " + getRole());
        System.out.println("Shift: " + getShift());
        System.out.println("\n--- Passenger Information ---");
        System.out.println("Name: " + getPassengerName());
        System.out.println("Age: " + getAge());
        System.out.println("Gender: " + getGender());
        System.out.println("Contact: " + getContact());
        System.out.println("\n--- Booking Details ---");
        System.out.println("Booking Date: " + getBookingDate());
        System.out.println("Seat Number: " + getSeatNumber());
        System.out.println("Travel Class: " + getTravelClass());
        System.out.println("\n--- Payment Information ---");
        System.out.println("Payment Date: " + getPaymentDate());
        System.out.println("Payment Method: " + getPaymentMethod());
        System.out.println("Amount Paid: $" + getAmountPaid());
        System.out.println("\n--- Fare Calculation ---");
        System.out.println("Total Fare: $" + String.format("%.2f", calculateFare()));
        System.out.println("===================================\n");
    }
}
    

