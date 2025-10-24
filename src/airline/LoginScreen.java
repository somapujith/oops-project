package airline;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class LoginScreen {
    public static void display(Stage primaryStage) {
        VBox layout = new VBox(30);
        layout.setStyle("-fx-padding: 60; -fx-background-color: #f8f8f8;");

        Button userBtn = new Button("USER Login");
        Button adminBtn = new Button("ADMIN Login");

        userBtn.setStyle("-fx-font-size: 18; -fx-background-color: #e0e0e0;");
        adminBtn.setStyle("-fx-font-size: 18; -fx-background-color: #e0e0e0;");

        userBtn.setOnAction(e -> {
            AirlineApp.showUserMenu(primaryStage);
        });
        adminBtn.setOnAction(e -> {
            DashboardScreen.display();
            primaryStage.close();
        });

        layout.getChildren().addAll(userBtn, adminBtn);
        Scene scene = new Scene(layout, 400, 250);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}
