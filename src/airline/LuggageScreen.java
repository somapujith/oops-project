package airline;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.ComboBox;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class LuggageScreen {
    public static void display() {
        Stage window = new Stage();
        window.setTitle("Luggage Handling");

        GridPane grid = new GridPane();
        grid.setVgap(10);
        grid.setHgap(10);

        Label bagIdLabel = new Label("Bag ID:");
        TextField bagIdInput = new TextField();
        grid.add(bagIdLabel, 0, 0);
        grid.add(bagIdInput, 1, 0);

        Label weightLabel = new Label("Weight (kg):");
        TextField weightInput = new TextField();
        grid.add(weightLabel, 0, 1);
        grid.add(weightInput, 1, 1);

        Label typeLabel = new Label("Type:");
        ComboBox<String> typeInput = new ComboBox<>();
        typeInput.getItems().addAll("Carry-on", "Checked-in", "Oversized");
        grid.add(typeLabel, 0, 2);
        grid.add(typeInput, 1, 2);

        Label passengerIdLabel = new Label("Passenger ID:");
        TextField passengerIdInput = new TextField();
        grid.add(passengerIdLabel, 0, 3);
        grid.add(passengerIdInput, 1, 3);

        Label flightIdLabel = new Label("Flight ID:");
        TextField flightIdInput = new TextField();
        grid.add(flightIdLabel, 0, 4);
        grid.add(flightIdInput, 1, 4);

        Label statusLabel = new Label("Status:");
        ComboBox<String> statusInput = new ComboBox<>();
        statusInput.getItems().addAll("Checked-In", "Lost", "Delivered", "On Hold", "Damaged");
        grid.add(statusLabel, 0, 5);
        grid.add(statusInput, 1, 5);

        Button submitBtn = new Button("Add Luggage");
        grid.add(submitBtn, 1, 6);

        submitBtn.setOnAction(e -> {
            try (java.sql.Connection conn = airline.DatabaseUtil.getConnection();
                 java.sql.PreparedStatement stmt = conn.prepareStatement(
                    "INSERT INTO Luggage (bagId, weight, type, passengerId, flightId, status) VALUES (?, ?, ?, ?, ?, ?)")
            ) {
                stmt.setString(1, bagIdInput.getText());
                stmt.setDouble(2, Double.parseDouble(weightInput.getText()));
                stmt.setString(3, typeInput.getValue());
                stmt.setInt(4, Integer.parseInt(passengerIdInput.getText()));
                stmt.setInt(5, Integer.parseInt(flightIdInput.getText()));
                stmt.setString(6, statusInput.getValue());
                stmt.executeUpdate();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
            window.close();
        });

        Scene scene = new Scene(grid, 500, 350);
        window.setScene(scene);
        window.show();
    }
}
