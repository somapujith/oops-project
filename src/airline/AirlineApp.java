package airline;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.geometry.Pos;

public class AirlineApp extends Application {
    @Override
    public void start(Stage primaryStage) {
        DatabaseSetup.initializeDatabase();
        primaryStage.setTitle("Airline Management System");
        LoginScreen.display(primaryStage);
    }

    // Show user menu (called from LoginScreen)
    public static void showUserMenu(Stage primaryStage) {
        Button passengerBtn = new Button("Passenger Registration");
        passengerBtn.setOnAction(e -> PassengerRegistrationScreen.display());

        Button flightBtn = new Button("Flight Scheduling");
        flightBtn.setOnAction(e -> FlightSchedulingScreen.display());

        Button ticketBtn = new Button("Ticket Booking");
        ticketBtn.setOnAction(e -> TicketBookingScreen.display());

        Button boardingBtn = new Button("Boarding Pass Issuance");
        boardingBtn.setOnAction(e -> BoardingPassScreen.display());

        Button luggageBtn = new Button("Luggage Handling");
        luggageBtn.setOnAction(e -> LuggageScreen.display());

            VBox layout = new VBox(20);
            layout.getChildren().addAll(passengerBtn, flightBtn, ticketBtn, boardingBtn, luggageBtn);
            layout.setAlignment(javafx.geometry.Pos.CENTER);
            layout.setStyle("-fx-background-color: linear-gradient(to bottom right, #e3f0ff, #f8f8f8); -fx-padding: 60;");

            String buttonStyle = "-fx-font-size: 16px; -fx-background-radius: 8; -fx-padding: 10 30; -fx-background-color: #4285f4; -fx-text-fill: white; -fx-effect: dropshadow(gaussian, #b0c4de, 4, 0.5, 0, 2);";
            passengerBtn.setStyle(buttonStyle);
            flightBtn.setStyle(buttonStyle);
            ticketBtn.setStyle(buttonStyle);
            boardingBtn.setStyle(buttonStyle);
            luggageBtn.setStyle(buttonStyle);

            passengerBtn.setOnMouseEntered(e -> passengerBtn.setStyle(buttonStyle + "-fx-background-color: #3367d6;"));
            passengerBtn.setOnMouseExited(e -> passengerBtn.setStyle(buttonStyle));
            flightBtn.setOnMouseEntered(e -> flightBtn.setStyle(buttonStyle + "-fx-background-color: #3367d6;"));
            flightBtn.setOnMouseExited(e -> flightBtn.setStyle(buttonStyle));
            ticketBtn.setOnMouseEntered(e -> ticketBtn.setStyle(buttonStyle + "-fx-background-color: #3367d6;"));
            ticketBtn.setOnMouseExited(e -> ticketBtn.setStyle(buttonStyle));
            boardingBtn.setOnMouseEntered(e -> boardingBtn.setStyle(buttonStyle + "-fx-background-color: #3367d6;"));
            boardingBtn.setOnMouseExited(e -> boardingBtn.setStyle(buttonStyle));
            luggageBtn.setOnMouseEntered(e -> luggageBtn.setStyle(buttonStyle + "-fx-background-color: #3367d6;"));
            luggageBtn.setOnMouseExited(e -> luggageBtn.setStyle(buttonStyle));

            Scene scene = new Scene(layout, 500, 400);
            primaryStage.setScene(scene);
            primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
