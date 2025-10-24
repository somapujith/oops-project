package airline;

public class Luggage {
    private String bagId;
    private double weight;
    private String type; // Carry-on, Checked-in, Oversized
    private Passenger passenger;
    private Flight flight;
    private String status; // Checked-In, Lost, Delivered, On Hold, Damaged

    public Luggage(String bagId, double weight, String type, Passenger passenger, Flight flight, String status) {
        this.bagId = bagId;
        this.weight = weight;
        this.type = type;
        this.passenger = passenger;
        this.flight = flight;
        this.status = status;
    }

    // Getters and setters
    public String getBagId() { return bagId; }
    public void setBagId(String bagId) { this.bagId = bagId; }
    public double getWeight() { return weight; }
    public void setWeight(double weight) { this.weight = weight; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public Passenger getPassenger() { return passenger; }
    public void setPassenger(Passenger passenger) { this.passenger = passenger; }
    public Flight getFlight() { return flight; }
    public void setFlight(Flight flight) { this.flight = flight; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
