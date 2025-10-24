package airline;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class AirlineSystem {
    private List<Passenger> passengers = new ArrayList<>();
    private List<Flight> flights = new ArrayList<>();
    private List<Ticket> tickets = new ArrayList<>();
    private List<BoardingPass> boardingPasses = new ArrayList<>();
    private List<Luggage> luggages = new ArrayList<>();

    // Passenger Registration
    public void registerPassenger(Passenger passenger) {
        passengers.add(passenger);
    }

    // Flight Scheduling
    public void scheduleFlight(Flight flight) {
        flights.add(flight);
    }

    // Ticket Booking
    public void bookTicket(Ticket ticket) {
        tickets.add(ticket);
    }

    // Boarding Pass Issuance
    public void issueBoardingPass(BoardingPass boardingPass) {
        boardingPasses.add(boardingPass);
    }

    // Luggage Handling
    public void addLuggage(Luggage luggage) {
        luggages.add(luggage);
    }

    // Getters for lists
    public List<Passenger> getPassengers() { return passengers; }
    public List<Flight> getFlights() { return flights; }
    public List<Ticket> getTickets() { return tickets; }
    public List<BoardingPass> getBoardingPasses() { return boardingPasses; }
    public List<Luggage> getLuggages() { return luggages; }

    // Example workflow
    public static void main(String[] args) {
        AirlineSystem system = new AirlineSystem();

        // 1. Passenger Registration
    // Initialize SQLite database
    DatabaseSetup.initializeDatabase();

    java.util.Calendar cal = java.util.Calendar.getInstance();
    cal.set(1990, java.util.Calendar.MAY, 15);
    Passenger passenger1 = new Passenger("John Doe", "john@example.com", "1234567890", "P1234567", cal.getTime());
    cal.set(1985, java.util.Calendar.NOVEMBER, 30);
    Passenger passenger2 = new Passenger("Jane Smith", "jane@example.com", "0987654321", "P7654321", cal.getTime());
        system.registerPassenger(passenger1);
        system.registerPassenger(passenger2);

        // 2. Flight Scheduling
    cal.set(2025, java.util.Calendar.OCTOBER, 25, 10, 0);
    java.util.Date depDate = cal.getTime();
    cal.set(2025, java.util.Calendar.OCTOBER, 25, 22, 0);
    java.util.Date arrDate = cal.getTime();
    Flight flight1 = new Flight("AI101", "JFK", "LHR", depDate, arrDate,
        "T1", "T5", "G12", "G5", 200, "Scheduled");
        system.scheduleFlight(flight1);

        // 3. Ticket Booking
    cal.set(2025, java.util.Calendar.SEPTEMBER, 20);
    java.util.Date bookingDate = cal.getTime();
    cal.set(2025, java.util.Calendar.OCTOBER, 25);
    java.util.Date travelDate = cal.getTime();
    Ticket ticket1 = new Ticket("T1001", bookingDate, passenger1, flight1, travelDate,
        1200.0, "Economy", "12A", "Booked", "Paid", false);
        system.bookTicket(ticket1);

        // 4. Boarding Pass Issuance
    cal.set(2025, java.util.Calendar.OCTOBER, 25, 9, 30);
    java.util.Date boardingTime = cal.getTime();
    BoardingPass bp1 = new BoardingPass("BP1001", flight1, passenger1, ticket1, boardingTime,
        "G12", "T1", "12A");
        system.issueBoardingPass(bp1);

        // 5. Luggage Handling
        Luggage luggage1 = new Luggage("BAG1001", 23.5, "Checked-in", passenger1, flight1, "Checked-In");
        system.addLuggage(luggage1);

        // Print summary
        System.out.println("--- Passengers ---");
        for (Passenger p : system.getPassengers()) {
            System.out.println(p.getFullName() + " | " + p.getPassportNumber());
        }

        System.out.println("\n--- Flights ---");
        for (Flight f : system.getFlights()) {
            System.out.println(f.getFlightNumber() + " | " + f.getDepartureAirport() + " -> " + f.getArrivalAirport());
        }

        System.out.println("\n--- Tickets ---");
        for (Ticket t : system.getTickets()) {
            System.out.println(t.getTicketNumber() + " | " + t.getPassenger().getFullName() + " | " + t.getFlight().getFlightNumber());
        }

        System.out.println("\n--- Boarding Passes ---");
        for (BoardingPass bp : system.getBoardingPasses()) {
            System.out.println(bp.getBoardingPassNumber() + " | " + bp.getPassenger().getFullName() + " | Seat: " + bp.getSeatNumber());
        }

        System.out.println("\n--- Luggage ---");
        for (Luggage l : system.getLuggages()) {
            System.out.println(l.getBagId() + " | " + l.getPassenger().getFullName() + " | Weight: " + l.getWeight());
        }
    }
}
