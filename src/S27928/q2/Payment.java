package S27928.q2;

import java.time.LocalDate;

public class Payment extends Booking{
    private LocalDate paymentDate;
    private String paymentMethod;
    private double amountPaid;

    public Payment(int id, LocalDate createDate, LocalDate updateDate, String airportName, String code, String location,
            String airlineName, String airlineCode, String contactEmail, String flightNumber, String departure,
            String destination, double baseFare, String pilotName, String licenseNumber, int experienceYears,
            String crewName, String role, String shift, String passangerName, int age, String gender, String contant,
            LocalDate bookingDate, String seatNumber, String travelClass, LocalDate paymentDate, String paymentMethod,
            double amountPaid) {
        super(id, createDate, updateDate, airportName, code, location, airlineName, airlineCode, contactEmail,
                flightNumber, departure, destination, baseFare, pilotName, licenseNumber, experienceYears, crewName,
                role, shift, passangerName, age, gender, contant, bookingDate, seatNumber, travelClass);
        this.paymentDate = paymentDate;
        this.paymentMethod = paymentMethod;
        this.amountPaid = amountPaid;
    }

    public LocalDate getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(LocalDate paymentDate) {
        this.paymentDate = paymentDate;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public double getAmountPaid() {
        return amountPaid;
    }

    public void setAmountPaid(double amountPaid) {
        this.amountPaid = amountPaid;
    }

    
    
    
}
