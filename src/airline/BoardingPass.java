package airline;

import java.util.Date;

public class BoardingPass {
    private String boardingPassNumber;
    private Flight flight;
    private Passenger passenger;
    private Ticket ticket;
    private Date boardingTime;
    private String departureGate;
    private String terminal;
    private String seatNumber;

    public BoardingPass(String boardingPassNumber, Flight flight, Passenger passenger, Ticket ticket, Date boardingTime,
                        String departureGate, String terminal, String seatNumber) {
        this.boardingPassNumber = boardingPassNumber;
        this.flight = flight;
        this.passenger = passenger;
        this.ticket = ticket;
        this.boardingTime = boardingTime;
        this.departureGate = departureGate;
        this.terminal = terminal;
        this.seatNumber = seatNumber;
    }

    // Getters and setters
    public String getBoardingPassNumber() { return boardingPassNumber; }
    public void setBoardingPassNumber(String boardingPassNumber) { this.boardingPassNumber = boardingPassNumber; }
    public Flight getFlight() { return flight; }
    public void setFlight(Flight flight) { this.flight = flight; }
    public Passenger getPassenger() { return passenger; }
    public void setPassenger(Passenger passenger) { this.passenger = passenger; }
    public Ticket getTicket() { return ticket; }
    public void setTicket(Ticket ticket) { this.ticket = ticket; }
    public Date getBoardingTime() { return boardingTime; }
    public void setBoardingTime(Date boardingTime) { this.boardingTime = boardingTime; }
    public String getDepartureGate() { return departureGate; }
    public void setDepartureGate(String departureGate) { this.departureGate = departureGate; }
    public String getTerminal() { return terminal; }
    public void setTerminal(String terminal) { this.terminal = terminal; }
    public String getSeatNumber() { return seatNumber; }
    public void setSeatNumber(String seatNumber) { this.seatNumber = seatNumber; }
}
