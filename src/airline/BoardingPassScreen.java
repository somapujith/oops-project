package airline;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class BoardingPassScreen {
    public static void display() {
        Stage window = new Stage();
        window.setTitle("Boarding Pass Issuance");

        GridPane grid = new GridPane();
        grid.setVgap(10);
        grid.setHgap(10);

        Label bpNumLabel = new Label("Boarding Pass Number:");
        TextField bpNumInput = new TextField();
        grid.add(bpNumLabel, 0, 0);
        grid.add(bpNumInput, 1, 0);

        Label flightIdLabel = new Label("Flight ID:");
        TextField flightIdInput = new TextField();
        grid.add(flightIdLabel, 0, 1);
        grid.add(flightIdInput, 1, 1);

        Label passengerIdLabel = new Label("Passenger ID:");
        TextField passengerIdInput = new TextField();
        grid.add(passengerIdLabel, 0, 2);
        grid.add(passengerIdInput, 1, 2);

        Label ticketIdLabel = new Label("Ticket ID:");
        TextField ticketIdInput = new TextField();
        grid.add(ticketIdLabel, 0, 3);
        grid.add(ticketIdInput, 1, 3);

        Label boardingTimeLabel = new Label("Boarding Time (YYYY-MM-DD HH:MM):");
        TextField boardingTimeInput = new TextField();
        grid.add(boardingTimeLabel, 0, 4);
        grid.add(boardingTimeInput, 1, 4);

        Label gateLabel = new Label("Departure Gate:");
        TextField gateInput = new TextField();
        grid.add(gateLabel, 0, 5);
        grid.add(gateInput, 1, 5);

        Label terminalLabel = new Label("Terminal:");
        TextField terminalInput = new TextField();
        grid.add(terminalLabel, 0, 6);
        grid.add(terminalInput, 1, 6);

        Label seatLabel = new Label("Seat Number:");
        TextField seatInput = new TextField();
        grid.add(seatLabel, 0, 7);
        grid.add(seatInput, 1, 7);

        Button submitBtn = new Button("Issue Boarding Pass");
        grid.add(submitBtn, 1, 8);

        submitBtn.setOnAction(e -> {
            try (java.sql.Connection conn = airline.DatabaseUtil.getConnection();
                 java.sql.PreparedStatement stmt = conn.prepareStatement(
                    "INSERT INTO BoardingPass (boardingPassNumber, flightId, passengerId, ticketId, boardingTime, departureGate, terminal, seatNumber) VALUES (?, ?, ?, ?, ?, ?, ?, ?)")
            ) {
                stmt.setString(1, bpNumInput.getText());
                stmt.setInt(2, Integer.parseInt(flightIdInput.getText()));
                stmt.setInt(3, Integer.parseInt(passengerIdInput.getText()));
                stmt.setInt(4, Integer.parseInt(ticketIdInput.getText()));
                stmt.setString(5, boardingTimeInput.getText());
                stmt.setString(6, gateInput.getText());
                stmt.setString(7, terminalInput.getText());
                stmt.setString(8, seatInput.getText());
                stmt.executeUpdate();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
            window.close();
        });

        Scene scene = new Scene(grid, 500, 400);
        window.setScene(scene);
        window.show();
    }
}
