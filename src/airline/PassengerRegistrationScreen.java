package airline;

import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.collections.ObservableList;
import javafx.collections.FXCollections;
import javafx.scene.control.Label;
import javafx.scene.Scene;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class PassengerRegistrationScreen {
    public static void display() {
        Stage window = new Stage();
        window.setTitle("Passenger Registration");

        GridPane grid = new GridPane();
        grid.setVgap(15);
        grid.setHgap(10);
        grid.setStyle("-fx-padding: 30; -fx-background-color: #f8f8f8;");

        Label infoLabel = new Label("Information");
        infoLabel.setStyle("-fx-font-size: 16; -fx-font-weight: bold;");
        grid.add(infoLabel, 0, 0, 2, 1);

        Label nameLabel = new Label("* Full Name:");
        TextField nameInput = new TextField();
        grid.add(nameLabel, 0, 1);
        grid.add(nameInput, 1, 1);

        Label emailLabel = new Label("Email:");
        TextField emailInput = new TextField();
        grid.add(emailLabel, 0, 2);
        grid.add(emailInput, 1, 2);

        Label phoneLabel = new Label("Phone Number:");
        TextField phoneInput = new TextField();
        grid.add(phoneLabel, 0, 3);
        grid.add(phoneInput, 1, 3);

        Label passportLabel = new Label("Passport Number:");
        TextField passportInput = new TextField();
        grid.add(passportLabel, 0, 4);
        grid.add(passportInput, 1, 4);

        Label dobLabel = new Label("Date of Birth:");
        javafx.scene.control.DatePicker dobInput = new javafx.scene.control.DatePicker();
        grid.add(dobLabel, 0, 5);
        grid.add(dobInput, 1, 5);

        javafx.scene.layout.HBox buttonBox = new javafx.scene.layout.HBox(10);
        Button cancelBtn = new Button("Cancel");
        Button saveNewBtn = new Button("Save & New");
        Button saveBtn = new Button("Save");
        buttonBox.getChildren().addAll(cancelBtn, saveNewBtn, saveBtn);
        grid.add(buttonBox, 1, 6);

        // Passenger history TableView and info removed

        cancelBtn.setOnAction(e -> window.close());

        saveBtn.setOnAction(e -> {
            String fullName = nameInput.getText();
            String email = emailInput.getText();
            String phone = phoneInput.getText();
            String passport = passportInput.getText();
            String dob = dobInput.getValue() != null ? dobInput.getValue().toString() : "";
            try (java.sql.Connection conn = airline.DatabaseUtil.getConnection();
                 java.sql.PreparedStatement stmt = conn.prepareStatement(
                    "INSERT INTO Passenger (fullName, email, phoneNumber, passportNumber, dateOfBirth) VALUES (?, ?, ?, ?, ?)")
            ) {
                stmt.setString(1, fullName);
                stmt.setString(2, email);
                stmt.setString(3, phone);
                stmt.setString(4, passport);
                stmt.setString(5, dob);
                stmt.executeUpdate();
                // ...existing code...
            } catch (Exception ex) {
                ex.printStackTrace();
            }
            window.close();
        });

        saveNewBtn.setOnAction(e -> {
            String fullName = nameInput.getText();
            String email = emailInput.getText();
            String phone = phoneInput.getText();
            String passport = passportInput.getText();
            String dob = dobInput.getValue() != null ? dobInput.getValue().toString() : "";
            try (java.sql.Connection conn = airline.DatabaseUtil.getConnection();
                 java.sql.PreparedStatement stmt = conn.prepareStatement(
                    "INSERT INTO Passenger (fullName, email, phoneNumber, passportNumber, dateOfBirth) VALUES (?, ?, ?, ?, ?)")
            ) {
                stmt.setString(1, fullName);
                stmt.setString(2, email);
                stmt.setString(3, phone);
                stmt.setString(4, passport);
                stmt.setString(5, dob);
                stmt.executeUpdate();
                // ...existing code...
            } catch (Exception ex) {
                ex.printStackTrace();
            }
            nameInput.clear();
            emailInput.clear();
            phoneInput.clear();
            passportInput.clear();
            dobInput.setValue(null);
        });

    Scene scene = new Scene(grid, 450, 350);
    window.setScene(scene);
    window.show();
    }
}
