package airline;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseSetup {
    public static void initializeDatabase() {
        try (Connection conn = DatabaseUtil.getConnection(); Statement stmt = conn.createStatement()) {
            // Passenger Table
            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS Passenger (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "fullName TEXT NOT NULL," +
                    "email TEXT," +
                    "phoneNumber TEXT," +
                    "passportNumber TEXT," +
                    "dateOfBirth TEXT)");

            // Flight Table
            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS Flight (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "flightNumber TEXT NOT NULL," +
                    "departureAirport TEXT," +
                    "arrivalAirport TEXT," +
                    "departureDateTime TEXT," +
                    "arrivalDateTime TEXT," +
                    "departureTerminal TEXT," +
                    "arrivalTerminal TEXT," +
                    "departureGate TEXT," +
                    "arrivalGate TEXT," +
                    "numberOfSeats INTEGER," +
                    "status TEXT)");


            // Ticket Table
            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS Ticket (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "ticketNumber TEXT," +
                    "bookingDate TEXT," +
                    "passengerId INTEGER," +
                    "flightId INTEGER," +
                    "travelDate TEXT," +
                    "ticketPrice REAL," +
                    "travelClass TEXT," +
                    "seatSelection TEXT," +
                    "ticketStatus TEXT," +
                    "paymentStatus TEXT," +
                    "loungeExcess INTEGER," +
                    "FOREIGN KEY(passengerId) REFERENCES Passenger(id)," +
                    "FOREIGN KEY(flightId) REFERENCES Flight(id)" +
                    ")");

            // BoardingPass Table
            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS BoardingPass (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "boardingPassNumber TEXT," +
                    "flightId INTEGER," +
                    "passengerId INTEGER," +
                    "ticketId INTEGER," +
                    "boardingTime TEXT," +
                    "departureGate TEXT," +
                    "terminal TEXT," +
                    "seatNumber TEXT," +
                    "FOREIGN KEY(flightId) REFERENCES Flight(id)," +
                    "FOREIGN KEY(passengerId) REFERENCES Passenger(id)," +
                    "FOREIGN KEY(ticketId) REFERENCES Ticket(id)" +
                    ")");

            // Luggage Table
            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS Luggage (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "bagId TEXT," +
                    "weight REAL," +
                    "type TEXT," +
                    "passengerId INTEGER," +
                    "flightId INTEGER," +
                    "status TEXT," +
                    "FOREIGN KEY(passengerId) REFERENCES Passenger(id)," +
                    "FOREIGN KEY(flightId) REFERENCES Flight(id)" +
                    ")");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
