package airline;

import java.util.Date;

public class Ticket {
    private String ticketNumber;
    private Date bookingDate;
    private Passenger passenger;
    private Flight flight;
    private Date travelDate;
    private double ticketPrice;
    private String travelClass; // Economy, Business, First Class
    private String seatSelection;
    private String ticketStatus; // Booked, Cancelled, Rescheduled, Checked-In
    private String paymentStatus; // Paid, Unpaid, Refunded, Partial
    private boolean loungeExcess;

    public Ticket(String ticketNumber, Date bookingDate, Passenger passenger, Flight flight, Date travelDate,
                  double ticketPrice, String travelClass, String seatSelection, String ticketStatus, String paymentStatus, boolean loungeExcess) {
        this.ticketNumber = ticketNumber;
        this.bookingDate = bookingDate;
        this.passenger = passenger;
        this.flight = flight;
        this.travelDate = travelDate;
        this.ticketPrice = ticketPrice;
        this.travelClass = travelClass;
        this.seatSelection = seatSelection;
        this.ticketStatus = ticketStatus;
        this.paymentStatus = paymentStatus;
        this.loungeExcess = loungeExcess;
    }

    // Getters and setters
    public String getTicketNumber() { return ticketNumber; }
    public void setTicketNumber(String ticketNumber) { this.ticketNumber = ticketNumber; }
    public Date getBookingDate() { return bookingDate; }
    public void setBookingDate(Date bookingDate) { this.bookingDate = bookingDate; }
    public Passenger getPassenger() { return passenger; }
    public void setPassenger(Passenger passenger) { this.passenger = passenger; }
    public Flight getFlight() { return flight; }
    public void setFlight(Flight flight) { this.flight = flight; }
    public Date getTravelDate() { return travelDate; }
    public void setTravelDate(Date travelDate) { this.travelDate = travelDate; }
    public double getTicketPrice() { return ticketPrice; }
    public void setTicketPrice(double ticketPrice) { this.ticketPrice = ticketPrice; }
    public String getTravelClass() { return travelClass; }
    public void setTravelClass(String travelClass) { this.travelClass = travelClass; }
    public String getSeatSelection() { return seatSelection; }
    public void setSeatSelection(String seatSelection) { this.seatSelection = seatSelection; }
    public String getTicketStatus() { return ticketStatus; }
    public void setTicketStatus(String ticketStatus) { this.ticketStatus = ticketStatus; }
    public String getPaymentStatus() { return paymentStatus; }
    public void setPaymentStatus(String paymentStatus) { this.paymentStatus = paymentStatus; }
    public boolean isLoungeExcess() { return loungeExcess; }
    public void setLoungeExcess(boolean loungeExcess) { this.loungeExcess = loungeExcess; }
}
