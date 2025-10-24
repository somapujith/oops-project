package airline;

import javafx.scene.Scene;
import javafx.scene.control.TabPane;
import javafx.scene.control.Tab;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.Label;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class DashboardScreen {
    public static void display() {
        Stage window = new Stage();
        window.setTitle("Airline Dashboards & Reports");

        TabPane tabPane = new TabPane();

        // Booking Trends Tab
        Tab bookingTrendsTab = new Tab("Booking Trends");
        bookingTrendsTab.setContent(getBookingTrendsContent());

        // Flight Occupancy Tab
        Tab flightOccupancyTab = new Tab("Flight Occupancy");
        flightOccupancyTab.setContent(getFlightOccupancyContent());

        // Passenger Overview Tab
        Tab passengerOverviewTab = new Tab("Passenger Overview");
        passengerOverviewTab.setContent(getPassengerOverviewContent());

        // Luggage Summary Tab
        Tab luggageSummaryTab = new Tab("Luggage Summary");
        luggageSummaryTab.setContent(getLuggageSummaryContent());

        // Revenue Dashboard Tab
        Tab revenueDashboardTab = new Tab("Revenue Dashboard");
        revenueDashboardTab.setContent(getRevenueDashboardContent());

        // Passenger History Tab
        Tab passengerHistoryTab = new Tab("Passenger History");
        passengerHistoryTab.setContent(getPassengerHistoryContent());

        // Ticket History Tab
        Tab ticketHistoryTab = new Tab("Ticket History");
        ticketHistoryTab.setContent(getTicketHistoryContent());

        // Flight History Tab
        Tab flightHistoryTab = new Tab("Flight History");
        flightHistoryTab.setContent(getFlightHistoryContent());

        // Luggage History Tab
        Tab luggageHistoryTab = new Tab("Luggage History");
        luggageHistoryTab.setContent(getLuggageHistoryContent());

        // Boarding Pass History Tab
        Tab boardingPassHistoryTab = new Tab("Boarding Pass History");
        boardingPassHistoryTab.setContent(getBoardingPassHistoryContent());

        tabPane.getTabs().addAll(
            bookingTrendsTab,
            flightOccupancyTab,
            passengerOverviewTab,
            luggageSummaryTab,
            revenueDashboardTab,
            passengerHistoryTab,
            ticketHistoryTab,
            flightHistoryTab,
            luggageHistoryTab,
            boardingPassHistoryTab
        );

        VBox layout = new VBox(tabPane);
        Scene scene = new Scene(layout, 900, 600);
        window.setScene(scene);
        window.show();
    }

    private static VBox getPassengerHistoryContent() {
        TableView<airline.Passenger> table = new TableView<>();
        TableColumn<airline.Passenger, String> nameCol = new TableColumn<>("Full Name");
        nameCol.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getFullName()));
        TableColumn<airline.Passenger, String> emailCol = new TableColumn<>("Email");
        emailCol.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getEmail()));
        TableColumn<airline.Passenger, String> phoneCol = new TableColumn<>("Phone");
        phoneCol.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getPhoneNumber()));
        TableColumn<airline.Passenger, String> passportCol = new TableColumn<>("Passport");
        passportCol.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getPassportNumber()));
        TableColumn<airline.Passenger, String> dobCol = new TableColumn<>("Date of Birth");
        dobCol.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(
            data.getValue().getDateOfBirth() != null ? data.getValue().getDateOfBirth().toString() : ""));
        table.getColumns().addAll(nameCol, emailCol, phoneCol, passportCol, dobCol);
        ObservableList<airline.Passenger> passengerList = FXCollections.observableArrayList();
        try (java.sql.Connection conn = airline.DatabaseUtil.getConnection();
             java.sql.Statement stmt = conn.createStatement();
             java.sql.ResultSet rs = stmt.executeQuery("SELECT fullName, email, phoneNumber, passportNumber, dateOfBirth FROM Passenger")) {
            while (rs.next()) {
                String fullName = rs.getString("fullName");
                String email = rs.getString("email");
                String phone = rs.getString("phoneNumber");
                String passport = rs.getString("passportNumber");
                String dobStr = rs.getString("dateOfBirth");
                java.sql.Date dob = null;
                if (dobStr != null && !dobStr.isEmpty()) {
                    try {
                        dob = java.sql.Date.valueOf(dobStr);
                    } catch (Exception ex) {
                        dob = null;
                    }
                }
                passengerList.add(new airline.Passenger(fullName, email, phone, passport, dob));
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        table.setItems(passengerList);
        return new VBox(new Label("Passenger History"), table);
    }

    private static VBox getBookingTrendsContent() {
        TableView<Object[]> table = new TableView<>();
        TableColumn<Object[], String> periodCol = new TableColumn<>("Period");
        periodCol.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty((String)data.getValue()[0]));
        TableColumn<Object[], String> countCol = new TableColumn<>("Tickets Booked");
        countCol.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(String.valueOf(data.getValue()[1])));
        table.getColumns().addAll(periodCol, countCol);
        ObservableList<Object[]> data = FXCollections.observableArrayList();
        try (java.sql.Connection conn = airline.DatabaseUtil.getConnection();
             java.sql.Statement stmt = conn.createStatement();
             java.sql.ResultSet rs = stmt.executeQuery("SELECT strftime('%Y-%m', bookingDate) AS period, COUNT(*) FROM Ticket GROUP BY period ORDER BY period DESC LIMIT 12")) {
            while (rs.next()) {
                data.add(new Object[]{rs.getString(1), rs.getInt(2)});
            }
        } catch (Exception ex) { ex.printStackTrace(); }
        table.setItems(data);
        return new VBox(new Label("Tickets Booked Per Month (Last 12 Months)"), table);
    }

    private static VBox getFlightOccupancyContent() {
        TableView<Object[]> table = new TableView<>();
        TableColumn<Object[], String> flightCol = new TableColumn<>("Flight");
        flightCol.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty((String)data.getValue()[0]));
        TableColumn<Object[], String> bookedCol = new TableColumn<>("Seats Booked");
        bookedCol.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(String.valueOf(data.getValue()[1])));
        TableColumn<Object[], String> availableCol = new TableColumn<>("Seats Available");
        availableCol.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(String.valueOf(data.getValue()[2])));
        table.getColumns().addAll(flightCol, bookedCol, availableCol);
        ObservableList<Object[]> data = FXCollections.observableArrayList();
        try (java.sql.Connection conn = airline.DatabaseUtil.getConnection();
             java.sql.Statement stmt = conn.createStatement();
             java.sql.ResultSet rs = stmt.executeQuery("SELECT F.flightId, COUNT(T.ticketId) AS booked, F.seatCapacity AS available FROM Flight F LEFT JOIN Ticket T ON F.flightId = T.flightId GROUP BY F.flightId")) {
            while (rs.next()) {
                data.add(new Object[]{rs.getString(1), rs.getInt(2), rs.getInt(3)});
            }
        } catch (Exception ex) { ex.printStackTrace(); }
        table.setItems(data);
        return new VBox(new Label("Flight Occupancy"), table);
    }

    private static VBox getPassengerOverviewContent() {
        TableView<Object[]> table = new TableView<>();
        TableColumn<Object[], String> labelCol = new TableColumn<>("Metric");
        labelCol.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty((String)data.getValue()[0]));
        TableColumn<Object[], String> valueCol = new TableColumn<>("Value");
        valueCol.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(String.valueOf(data.getValue()[1])));
        table.getColumns().addAll(labelCol, valueCol);
        ObservableList<Object[]> data = FXCollections.observableArrayList();
        try (java.sql.Connection conn = airline.DatabaseUtil.getConnection();
             java.sql.Statement stmt = conn.createStatement()) {
            // Total registered passengers
            try (java.sql.ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM Passenger")) {
                if (rs.next()) data.add(new Object[]{"Total Passengers", rs.getInt(1)});
            }
            // Most frequent flyer
            try (java.sql.ResultSet rs = stmt.executeQuery("SELECT P.fullName, COUNT(T.ticketId) AS bookings FROM Passenger P JOIN Ticket T ON P.passengerId = T.passengerId GROUP BY P.passengerId ORDER BY bookings DESC LIMIT 1")) {
                if (rs.next()) data.add(new Object[]{"Most Frequent Flyer", rs.getString(1) + " (" + rs.getInt(2) + " bookings)"});
            }
        } catch (Exception ex) { ex.printStackTrace(); }
        table.setItems(data);
        return new VBox(new Label("Passenger Overview"), table);
    }

    private static VBox getLuggageSummaryContent() {
        TableView<Object[]> table = new TableView<>();
        TableColumn<Object[], String> flightCol = new TableColumn<>("Flight");
        flightCol.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty((String)data.getValue()[0]));
        TableColumn<Object[], String> luggageCol = new TableColumn<>("Total Luggage");
        luggageCol.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(String.valueOf(data.getValue()[1])));
        table.getColumns().addAll(flightCol, luggageCol);
        ObservableList<Object[]> data = FXCollections.observableArrayList();
        try (java.sql.Connection conn = airline.DatabaseUtil.getConnection();
             java.sql.Statement stmt = conn.createStatement();
             java.sql.ResultSet rs = stmt.executeQuery("SELECT F.flightId, COUNT(L.bagId) FROM Flight F LEFT JOIN Luggage L ON F.flightId = L.flightId GROUP BY F.flightId")) {
            while (rs.next()) {
                data.add(new Object[]{rs.getString(1), rs.getInt(2)});
            }
        } catch (Exception ex) { ex.printStackTrace(); }
        table.setItems(data);
        return new VBox(new Label("Luggage Summary Per Flight"), table);
    }

    private static VBox getRevenueDashboardContent() {
        TableView<Object[]> table = new TableView<>();
        TableColumn<Object[], String> labelCol = new TableColumn<>("Metric");
        labelCol.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty((String)data.getValue()[0]));
        TableColumn<Object[], String> valueCol = new TableColumn<>("Value");
        valueCol.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(String.valueOf(data.getValue()[1])));
        table.getColumns().addAll(labelCol, valueCol);
        ObservableList<Object[]> data = FXCollections.observableArrayList();
        try (java.sql.Connection conn = airline.DatabaseUtil.getConnection();
             java.sql.Statement stmt = conn.createStatement()) {
            // Total revenue
            try (java.sql.ResultSet rs = stmt.executeQuery("SELECT SUM(paymentAmount) FROM Ticket")) {
                if (rs.next()) data.add(new Object[]{"Total Revenue", rs.getDouble(1)});
            }
            // Average ticket price
            try (java.sql.ResultSet rs = stmt.executeQuery("SELECT AVG(paymentAmount) FROM Ticket")) {
                if (rs.next()) data.add(new Object[]{"Average Ticket Price", rs.getDouble(1)});
            }
        } catch (Exception ex) { ex.printStackTrace(); }
        table.setItems(data);
        return new VBox(new Label("Revenue Dashboard"), table);
    }

    // Add new methods for each history tab
    private static VBox getTicketHistoryContent() {
        TableView<Object[]> table = new TableView<>();
        String[] columns = {"ticketId", "ticketNumber", "bookingDate", "passengerId", "flightId", "travelDate", "ticketPrice", "travelClass", "seatSelection", "ticketStatus", "paymentStatus", "loungeExcess", "paymentAmount"};
        for (int i = 0; i < columns.length; i++) {
            TableColumn<Object[], String> col = new TableColumn<>(columns[i]);
            final int idx = i;
            col.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(String.valueOf(data.getValue()[idx])));
            table.getColumns().add(col);
        }
        ObservableList<Object[]> data = FXCollections.observableArrayList();
        try (java.sql.Connection conn = airline.DatabaseUtil.getConnection();
             java.sql.Statement stmt = conn.createStatement();
             java.sql.ResultSet rs = stmt.executeQuery("SELECT ticketId, ticketNumber, bookingDate, passengerId, flightId, travelDate, ticketPrice, travelClass, seatSelection, ticketStatus, paymentStatus, loungeExcess, paymentAmount FROM Ticket")) {
            while (rs.next()) {
                Object[] row = new Object[columns.length];
                for (int i = 0; i < columns.length; i++) {
                    row[i] = rs.getObject(columns[i]);
                }
                data.add(row);
            }
        } catch (Exception ex) { ex.printStackTrace(); }
        table.setItems(data);
        return new VBox(new Label("Ticket History"), table);
    }

    private static VBox getFlightHistoryContent() {
        TableView<Object[]> table = new TableView<>();
        String[] columns = {"flightId", "flightNumber", "departureAirport", "arrivalAirport", "departureDateTime", "arrivalDateTime", "departureTerminal", "arrivalTerminal", "departureGate", "arrivalGate", "numberOfSeats", "status", "seatCapacity"};
        for (int i = 0; i < columns.length; i++) {
            TableColumn<Object[], String> col = new TableColumn<>(columns[i]);
            final int idx = i;
            col.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(String.valueOf(data.getValue()[idx])));
            table.getColumns().add(col);
        }
        ObservableList<Object[]> data = FXCollections.observableArrayList();
        try (java.sql.Connection conn = airline.DatabaseUtil.getConnection();
             java.sql.Statement stmt = conn.createStatement();
             java.sql.ResultSet rs = stmt.executeQuery("SELECT flightId, flightNumber, departureAirport, arrivalAirport, departureDateTime, arrivalDateTime, departureTerminal, arrivalTerminal, departureGate, arrivalGate, numberOfSeats, status, seatCapacity FROM Flight")) {
            while (rs.next()) {
                Object[] row = new Object[columns.length];
                for (int i = 0; i < columns.length; i++) {
                    row[i] = rs.getObject(columns[i]);
                }
                data.add(row);
            }
        } catch (Exception ex) { ex.printStackTrace(); }
        table.setItems(data);
        return new VBox(new Label("Flight History"), table);
    }

    private static VBox getLuggageHistoryContent() {
        TableView<Object[]> table = new TableView<>();
        String[] columns = {"bagId", "weight", "type", "passengerId", "flightId", "status"};
        for (int i = 0; i < columns.length; i++) {
            TableColumn<Object[], String> col = new TableColumn<>(columns[i]);
            final int idx = i;
            col.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(String.valueOf(data.getValue()[idx])));
            table.getColumns().add(col);
        }
        ObservableList<Object[]> data = FXCollections.observableArrayList();
        try (java.sql.Connection conn = airline.DatabaseUtil.getConnection();
             java.sql.Statement stmt = conn.createStatement();
             java.sql.ResultSet rs = stmt.executeQuery("SELECT bagId, weight, type, passengerId, flightId, status FROM Luggage")) {
            while (rs.next()) {
                Object[] row = new Object[columns.length];
                for (int i = 0; i < columns.length; i++) {
                    row[i] = rs.getObject(columns[i]);
                }
                data.add(row);
            }
        } catch (Exception ex) { ex.printStackTrace(); }
        table.setItems(data);
        return new VBox(new Label("Luggage History"), table);
    }

    private static VBox getBoardingPassHistoryContent() {
        TableView<Object[]> table = new TableView<>();
        String[] columns = {"boardingPassNumber", "flightId", "passengerId", "ticketId", "boardingTime", "departureGate", "terminal", "seatNumber"};
        for (int i = 0; i < columns.length; i++) {
            TableColumn<Object[], String> col = new TableColumn<>(columns[i]);
            final int idx = i;
            col.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(String.valueOf(data.getValue()[idx])));
            table.getColumns().add(col);
        }
        ObservableList<Object[]> data = FXCollections.observableArrayList();
        try (java.sql.Connection conn = airline.DatabaseUtil.getConnection();
             java.sql.Statement stmt = conn.createStatement();
             java.sql.ResultSet rs = stmt.executeQuery("SELECT boardingPassNumber, flightId, passengerId, ticketId, boardingTime, departureGate, terminal, seatNumber FROM BoardingPass")) {
            while (rs.next()) {
                Object[] row = new Object[columns.length];
                for (int i = 0; i < columns.length; i++) {
                    row[i] = rs.getObject(columns[i]);
                }
                data.add(row);
            }
        } catch (Exception ex) { ex.printStackTrace(); }
        table.setItems(data);
        return new VBox(new Label("Boarding Pass History"), table);
    }
}