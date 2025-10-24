package airline;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class TicketBookingScreen {
    public static void display() {
        Stage window = new Stage();
        window.setTitle("New Ticket");

        GridPane grid = new GridPane();
        grid.setVgap(15);
        grid.setHgap(10);
        grid.setStyle("-fx-padding: 30; -fx-background-color: #f8f8f8;");

        Label infoLabel = new Label("Information");
        infoLabel.setStyle("-fx-font-size: 16; -fx-font-weight: bold;");
        grid.add(infoLabel, 0, 0, 2, 1);

        Label ticketNumLabel = new Label("Ticket Number:");
        TextField ticketNumInput = new TextField();
        grid.add(ticketNumLabel, 0, 1);
        grid.add(ticketNumInput, 1, 1);

        Label bookingDateLabel = new Label("Booking Date:");
        javafx.scene.control.DatePicker bookingDateInput = new javafx.scene.control.DatePicker();
        grid.add(bookingDateLabel, 0, 2);
        grid.add(bookingDateInput, 1, 2);

        Label passengerLabel = new Label("Passenger ID:");
        TextField passengerInput = new TextField();
        passengerInput.setPromptText("Search Passengers...");
        grid.add(passengerLabel, 0, 3);
        grid.add(passengerInput, 1, 3);

        Label flightLabel = new Label("Flight ID:");
        TextField flightInput = new TextField();
        flightInput.setPromptText("Search Flights...");
        grid.add(flightLabel, 0, 4);
        grid.add(flightInput, 1, 4);

        Label travelDateLabel = new Label("Travel Date:");
        javafx.scene.control.DatePicker travelDateInput = new javafx.scene.control.DatePicker();
        grid.add(travelDateLabel, 0, 5);
        grid.add(travelDateInput, 1, 5);

        Label priceLabel = new Label("Ticket Price:");
        TextField priceInput = new TextField();
        grid.add(priceLabel, 0, 6);
        grid.add(priceInput, 1, 6);

        Label classLabel = new Label("Class:");
        javafx.scene.control.ComboBox<String> classInput = new javafx.scene.control.ComboBox<>();
        classInput.getItems().addAll("Economy", "Business", "First Class");
        grid.add(classLabel, 0, 7);
        grid.add(classInput, 1, 7);

        Label seatLabel = new Label("Select Seats:");
        javafx.scene.control.ComboBox<String> seatInput = new javafx.scene.control.ComboBox<>();
        seatInput.getItems().addAll("12A", "14B", "16C", "18D", "Other");
        grid.add(seatLabel, 0, 8);
        grid.add(seatInput, 1, 8);

        Label statusLabel = new Label("Ticket Status:");
        javafx.scene.control.ComboBox<String> statusInput = new javafx.scene.control.ComboBox<>();
        statusInput.getItems().addAll("Booked", "Cancelled", "Rescheduled", "Checked-In");
        grid.add(statusLabel, 0, 9);
        grid.add(statusInput, 1, 9);

        Label paymentLabel = new Label("Payment Status:");
        javafx.scene.control.ComboBox<String> paymentInput = new javafx.scene.control.ComboBox<>();
        paymentInput.getItems().addAll("Paid", "Unpaid", "Refunded", "Partial");
        grid.add(paymentLabel, 0, 10);
        grid.add(paymentInput, 1, 10);

        Label loungeLabel = new Label("Lounge Access:");
        javafx.scene.control.CheckBox loungeInput = new javafx.scene.control.CheckBox();
        grid.add(loungeLabel, 0, 11);
        grid.add(loungeInput, 1, 11);

        javafx.scene.layout.HBox buttonBox = new javafx.scene.layout.HBox(10);
        Button cancelBtn = new Button("Cancel");
        Button saveNewBtn = new Button("Save & New");
        Button saveBtn = new Button("Save");
        buttonBox.getChildren().addAll(cancelBtn, saveNewBtn, saveBtn);
        grid.add(buttonBox, 1, 12);

        cancelBtn.setOnAction(e -> window.close());

        saveBtn.setOnAction(e -> {
            try (java.sql.Connection conn = airline.DatabaseUtil.getConnection();
                 java.sql.PreparedStatement stmt = conn.prepareStatement(
                    "INSERT INTO Ticket (ticketNumber, bookingDate, passengerId, flightId, travelDate, ticketPrice, travelClass, seatSelection, ticketStatus, paymentStatus, loungeExcess) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)")
            ) {
                stmt.setString(1, ticketNumInput.getText());
                stmt.setString(2, bookingDateInput.getValue() != null ? bookingDateInput.getValue().toString() : "");
                stmt.setInt(3, Integer.parseInt(passengerInput.getText()));
                stmt.setInt(4, Integer.parseInt(flightInput.getText()));
                stmt.setString(5, travelDateInput.getValue() != null ? travelDateInput.getValue().toString() : "");
                stmt.setDouble(6, Double.parseDouble(priceInput.getText()));
                stmt.setString(7, classInput.getValue());
                stmt.setString(8, seatInput.getValue());
                stmt.setString(9, statusInput.getValue());
                stmt.setString(10, paymentInput.getValue());
                stmt.setInt(11, loungeInput.isSelected() ? 1 : 0);
                stmt.executeUpdate();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
            window.close();
        });

        saveNewBtn.setOnAction(e -> {
            try (java.sql.Connection conn = airline.DatabaseUtil.getConnection();
                 java.sql.PreparedStatement stmt = conn.prepareStatement(
                    "INSERT INTO Ticket (ticketNumber, bookingDate, passengerId, flightId, travelDate, ticketPrice, travelClass, seatSelection, ticketStatus, paymentStatus, loungeExcess) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)")
            ) {
                stmt.setString(1, ticketNumInput.getText());
                stmt.setString(2, bookingDateInput.getValue() != null ? bookingDateInput.getValue().toString() : "");
                stmt.setInt(3, Integer.parseInt(passengerInput.getText()));
                stmt.setInt(4, Integer.parseInt(flightInput.getText()));
                stmt.setString(5, travelDateInput.getValue() != null ? travelDateInput.getValue().toString() : "");
                stmt.setDouble(6, Double.parseDouble(priceInput.getText()));
                stmt.setString(7, classInput.getValue());
                stmt.setString(8, seatInput.getValue());
                stmt.setString(9, statusInput.getValue());
                stmt.setString(10, paymentInput.getValue());
                stmt.setInt(11, loungeInput.isSelected() ? 1 : 0);
                stmt.executeUpdate();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
            ticketNumInput.clear();
            bookingDateInput.setValue(null);
            passengerInput.clear();
            flightInput.clear();
            travelDateInput.setValue(null);
            priceInput.clear();
            classInput.setValue(null);
            seatInput.setValue(null);
            statusInput.setValue(null);
            paymentInput.setValue(null);
            loungeInput.setSelected(false);
        });

        Scene scene = new Scene(grid, 600, 600);
        window.setScene(scene);
        window.show();
    }
}
