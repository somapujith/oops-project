package airline;

import java.util.Date;

public class Flight {
    private String flightNumber;
    private String departureAirport;
    private String arrivalAirport;
    private Date departureDateTime;
    private Date arrivalDateTime;
    private String departureTerminal;
    private String arrivalTerminal;
    private String departureGate;
    private String arrivalGate;
    private int numberOfSeats;
    private String status; // Scheduled, Delayed, Cancelled, Completed

    public Flight(String flightNumber, String departureAirport, String arrivalAirport, Date departureDateTime, Date arrivalDateTime,
                  String departureTerminal, String arrivalTerminal, String departureGate, String arrivalGate, int numberOfSeats, String status) {
        this.flightNumber = flightNumber;
        this.departureAirport = departureAirport;
        this.arrivalAirport = arrivalAirport;
        this.departureDateTime = departureDateTime;
        this.arrivalDateTime = arrivalDateTime;
        this.departureTerminal = departureTerminal;
        this.arrivalTerminal = arrivalTerminal;
        this.departureGate = departureGate;
        this.arrivalGate = arrivalGate;
        this.numberOfSeats = numberOfSeats;
        this.status = status;
    }

    // Getters and setters
    public String getFlightNumber() { return flightNumber; }
    public void setFlightNumber(String flightNumber) { this.flightNumber = flightNumber; }
    public String getDepartureAirport() { return departureAirport; }
    public void setDepartureAirport(String departureAirport) { this.departureAirport = departureAirport; }
    public String getArrivalAirport() { return arrivalAirport; }
    public void setArrivalAirport(String arrivalAirport) { this.arrivalAirport = arrivalAirport; }
    public Date getDepartureDateTime() { return departureDateTime; }
    public void setDepartureDateTime(Date departureDateTime) { this.departureDateTime = departureDateTime; }
    public Date getArrivalDateTime() { return arrivalDateTime; }
    public void setArrivalDateTime(Date arrivalDateTime) { this.arrivalDateTime = arrivalDateTime; }
    public String getDepartureTerminal() { return departureTerminal; }
    public void setDepartureTerminal(String departureTerminal) { this.departureTerminal = departureTerminal; }
    public String getArrivalTerminal() { return arrivalTerminal; }
    public void setArrivalTerminal(String arrivalTerminal) { this.arrivalTerminal = arrivalTerminal; }
    public String getDepartureGate() { return departureGate; }
    public void setDepartureGate(String departureGate) { this.departureGate = departureGate; }
    public String getArrivalGate() { return arrivalGate; }
    public void setArrivalGate(String arrivalGate) { this.arrivalGate = arrivalGate; }
    public int getNumberOfSeats() { return numberOfSeats; }
    public void setNumberOfSeats(int numberOfSeats) { this.numberOfSeats = numberOfSeats; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
