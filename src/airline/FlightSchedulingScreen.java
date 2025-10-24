package airline;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.control.ComboBox;
import javafx.stage.Stage;

public class FlightSchedulingScreen {
    public static void display() {
        Stage window = new Stage();
        window.setTitle("New Flight");

        GridPane grid = new GridPane();
        grid.setVgap(15);
        grid.setHgap(10);
        grid.setStyle("-fx-padding: 30; -fx-background-color: #f8f8f8;");

        Label infoLabel = new Label("Information");
        infoLabel.setStyle("-fx-font-size: 16; -fx-font-weight: bold;");
        grid.add(infoLabel, 0, 0, 2, 1);

        Label flightNumLabel = new Label("* Flight Number:");
        TextField flightNumInput = new TextField();
        grid.add(flightNumLabel, 0, 1);
        grid.add(flightNumInput, 1, 1);

        Label depAirportLabel = new Label("Departure Airport:");
        ComboBox<String> depAirportInput = new ComboBox<>();
        depAirportInput.getItems().addAll("JFK", "LHR", "DXB", "DEL", "CDG", "Other");
        grid.add(depAirportLabel, 0, 2);
        grid.add(depAirportInput, 1, 2);

        Label arrAirportLabel = new Label("Arrival Airport:");
        ComboBox<String> arrAirportInput = new ComboBox<>();
        arrAirportInput.getItems().addAll("JFK", "LHR", "DXB", "DEL", "CDG", "Other");
        grid.add(arrAirportLabel, 0, 3);
        grid.add(arrAirportInput, 1, 3);

        Label depDateLabel = new Label("Departure Date:");
        javafx.scene.control.DatePicker depDateInput = new javafx.scene.control.DatePicker();
        grid.add(depDateLabel, 0, 4);
        grid.add(depDateInput, 1, 4);

        Label depTimeLabel = new Label("Departure Time (HH:MM):");
        TextField depTimeInput = new TextField();
        grid.add(depTimeLabel, 0, 5);
        grid.add(depTimeInput, 1, 5);

        Label arrDateLabel = new Label("Arrival Date:");
        javafx.scene.control.DatePicker arrDateInput = new javafx.scene.control.DatePicker();
        grid.add(arrDateLabel, 0, 6);
        grid.add(arrDateInput, 1, 6);

        Label arrTimeLabel = new Label("Arrival Time (HH:MM):");
        TextField arrTimeInput = new TextField();
        grid.add(arrTimeLabel, 0, 7);
        grid.add(arrTimeInput, 1, 7);

        Label depTerminalLabel = new Label("Departure Terminal:");
        ComboBox<String> depTerminalInput = new ComboBox<>();
        depTerminalInput.getItems().addAll("T1", "T2", "T3", "Other");
        grid.add(depTerminalLabel, 0, 8);
        grid.add(depTerminalInput, 1, 8);

        Label arrTerminalLabel = new Label("Arrival Terminal:");
        ComboBox<String> arrTerminalInput = new ComboBox<>();
        arrTerminalInput.getItems().addAll("T1", "T2", "T3", "Other");
        grid.add(arrTerminalLabel, 0, 9);
        grid.add(arrTerminalInput, 1, 9);

        Label depGateLabel = new Label("Departure Gate:");
        TextField depGateInput = new TextField();
        grid.add(depGateLabel, 0, 10);
        grid.add(depGateInput, 1, 10);

        Label arrGateLabel = new Label("Arrival Gate:");
        TextField arrGateInput = new TextField();
        grid.add(arrGateLabel, 0, 11);
        grid.add(arrGateInput, 1, 11);

        Label seatsLabel = new Label("Number of Seats:");
        TextField seatsInput = new TextField();
        grid.add(seatsLabel, 0, 12);
        grid.add(seatsInput, 1, 12);

        Label statusLabel = new Label("Status:");
        ComboBox<String> statusInput = new ComboBox<>();
        statusInput.getItems().addAll("Scheduled", "Delayed", "Cancelled", "Completed");
        grid.add(statusLabel, 0, 13);
        grid.add(statusInput, 1, 13);

        javafx.scene.layout.HBox buttonBox = new javafx.scene.layout.HBox(10);
        Button cancelBtn = new Button("Cancel");
        Button saveNewBtn = new Button("Save & New");
        Button saveBtn = new Button("Save");
        buttonBox.getChildren().addAll(cancelBtn, saveNewBtn, saveBtn);
        grid.add(buttonBox, 1, 14);

        cancelBtn.setOnAction(e -> window.close());

        saveBtn.setOnAction(e -> {
            String flightNumber = flightNumInput.getText();
            String depAirport = depAirportInput.getValue();
            String arrAirport = arrAirportInput.getValue();
            String depDate = depDateInput.getValue() != null ? depDateInput.getValue().toString() : "";
            String depTime = depTimeInput.getText();
            String arrDate = arrDateInput.getValue() != null ? arrDateInput.getValue().toString() : "";
            String arrTime = arrTimeInput.getText();
            String depTerminal = depTerminalInput.getValue();
            String arrTerminal = arrTerminalInput.getValue();
            String depGate = depGateInput.getText();
            String arrGate = arrGateInput.getText();
            int seats = Integer.parseInt(seatsInput.getText());
            String status = statusInput.getValue();
            try (java.sql.Connection conn = airline.DatabaseUtil.getConnection();
                 java.sql.PreparedStatement stmt = conn.prepareStatement(
                    "INSERT INTO Flight (flightNumber, departureAirport, arrivalAirport, departureDateTime, arrivalDateTime, departureTerminal, arrivalTerminal, departureGate, arrivalGate, numberOfSeats, status) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)")
            ) {
                stmt.setString(1, flightNumber);
                stmt.setString(2, depAirport);
                stmt.setString(3, arrAirport);
                stmt.setString(4, depDate + " " + depTime);
                stmt.setString(5, arrDate + " " + arrTime);
                stmt.setString(6, depTerminal);
                stmt.setString(7, arrTerminal);
                stmt.setString(8, depGate);
                stmt.setString(9, arrGate);
                stmt.setInt(10, seats);
                stmt.setString(11, status);
                stmt.executeUpdate();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
            window.close();
        });

        saveNewBtn.setOnAction(e -> {
            String flightNumber = flightNumInput.getText();
            String depAirport = depAirportInput.getValue();
            String arrAirport = arrAirportInput.getValue();
            String depDate = depDateInput.getValue() != null ? depDateInput.getValue().toString() : "";
            String depTime = depTimeInput.getText();
            String arrDate = arrDateInput.getValue() != null ? arrDateInput.getValue().toString() : "";
            String arrTime = arrTimeInput.getText();
            String depTerminal = depTerminalInput.getValue();
            String arrTerminal = arrTerminalInput.getValue();
            String depGate = depGateInput.getText();
            String arrGate = arrGateInput.getText();
            int seats = Integer.parseInt(seatsInput.getText());
            String status = statusInput.getValue();
            try (java.sql.Connection conn = airline.DatabaseUtil.getConnection();
                 java.sql.PreparedStatement stmt = conn.prepareStatement(
                    "INSERT INTO Flight (flightNumber, departureAirport, arrivalAirport, departureDateTime, arrivalDateTime, departureTerminal, arrivalTerminal, departureGate, arrivalGate, numberOfSeats, status) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)")
            ) {
                stmt.setString(1, flightNumber);
                stmt.setString(2, depAirport);
                stmt.setString(3, arrAirport);
                stmt.setString(4, depDate + " " + depTime);
                stmt.setString(5, arrDate + " " + arrTime);
                stmt.setString(6, depTerminal);
                stmt.setString(7, arrTerminal);
                stmt.setString(8, depGate);
                stmt.setString(9, arrGate);
                stmt.setInt(10, seats);
                stmt.setString(11, status);
                stmt.executeUpdate();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
            flightNumInput.clear();
            depAirportInput.setValue(null);
            arrAirportInput.setValue(null);
            depDateInput.setValue(null);
            depTimeInput.clear();
            arrDateInput.setValue(null);
            arrTimeInput.clear();
            depTerminalInput.setValue(null);
            arrTerminalInput.setValue(null);
            depGateInput.clear();
            arrGateInput.clear();
            seatsInput.clear();
            statusInput.setValue(null);
        });

        Scene scene = new Scene(grid, 600, 650);
        window.setScene(scene);
        window.show();
    }
}
