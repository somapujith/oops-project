package airline;

import javafx.scene.Scene;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.Label;
import javafx.collections.ObservableList;
import javafx.collections.FXCollections;
import javafx.stage.Stage;
import javafx.scene.layout.VBox;

public class PassengerHistoryScreen {
    public static void display() {
        Stage window = new Stage();
        window.setTitle("Passenger History");

        TableView<airline.Passenger> tableView = new TableView<>();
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
        tableView.getColumns().addAll(nameCol, emailCol, phoneCol, passportCol, dobCol);
        tableView.setPrefHeight(400);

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
        tableView.setItems(passengerList);

        VBox layout = new VBox(10);
        layout.setStyle("-fx-padding: 30; -fx-background-color: #f8f8f8;");
        layout.getChildren().addAll(new Label("Passenger History"), tableView);

        Scene scene = new Scene(layout, 800, 500);
        window.setScene(scene);
        window.show();
    }
}
