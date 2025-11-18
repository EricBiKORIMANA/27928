package S27928.q2;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("ID: 27928 ");

        try {
            System.out.println("=== FLIGHT BOOKING SYSTEM ===\n");

            System.out.print("Enter Booking ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Airport Name: ");
            String airportName = sc.nextLine();
            System.out.print("Enter Airport Code (3 uppercase letters): ");
            String airportCode = sc.nextLine();
            System.out.print("Enter Airport Location: ");
            String location = sc.nextLine();

            System.out.print("Enter Airline Name: ");
            String airlineName = sc.nextLine();
            System.out.print("Enter Airline Code (2-4 letters): ");
            String airlineCode = sc.nextLine();
            System.out.print("Enter Contact Email: ");
            String email = sc.nextLine();

            System.out.print("Enter Flight Number: ");
            String flightNumber = sc.nextLine();
            System.out.print("Enter Departure City: ");
            String departure = sc.nextLine();
            System.out.print("Enter Destination City: ");
            String destination = sc.nextLine();
            System.out.print("Enter Base Fare: ");
            double baseFare = sc.nextDouble();
            sc.nextLine();

            System.out.print("Enter Pilot Name: ");
            String pilotName = sc.nextLine();
            System.out.print("Enter License Number: ");
            String license = sc.nextLine();
            System.out.print("Enter Experience Years: ");
            int experience = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Cabin Crew Name: ");
            String crewName = sc.nextLine();
            System.out.print("Enter Crew Role: ");
            String role = sc.nextLine();
            System.out.print("Enter Shift (Day/Night): ");
            String shift = sc.nextLine();

            System.out.print("Enter Passenger Name: ");
            String passengerName = sc.nextLine();
            System.out.print("Enter Age: ");
            int age = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter Gender (Male/Female/Other): ");
            String gender = sc.nextLine();
            System.out.print("Enter Contact Number: ");
            String contact = sc.nextLine();

            System.out.print("Enter Seat Number: ");
            String seatNumber = sc.nextLine();
            System.out.print("Enter Travel Class (Economy/Business/First): ");
            String travelClass = sc.nextLine();

            System.out.print("Enter Payment Method: ");
            String paymentMethod = sc.nextLine();
            System.out.print("Enter Amount Paid: ");
            double amountPaid = sc.nextDouble();
            sc.nextLine();

            System.out.print("Enter Ticket Number: ");
            String ticketNumber = sc.nextLine();

            LocalDate today = LocalDate.now();

            Ticket ticket = new Ticket(
                    id, today, today, airportName, airportCode, location,
                    airlineName, airlineCode, email, flightNumber, departure, destination, baseFare,
                    pilotName, license, experience, crewName, role, shift,
                    passengerName, age, gender, contact, today, seatNumber, travelClass,
                    today, paymentMethod, amountPaid, ticketNumber, today);

            ticket.displayTicket();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}