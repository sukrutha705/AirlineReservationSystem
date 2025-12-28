package com.airline;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class Main extends Application {

    // GLOBAL STAGE ACCESS
    public static Stage stage;

    @Override
    public void start(Stage primaryStage) throws IOException {

        stage = primaryStage;

        Parent root = loadFXML("login");
        Scene scene = new Scene(root, 900, 600);

        stage.setTitle("Airline Reservation System");
        stage.setScene(scene);
        stage.centerOnScreen();
        stage.show();
    }

    // 🔥 SAFE SCREEN SWITCHING (USED EVERYWHERE)
    public static void setRoot(String fxml) throws IOException {

        Parent root = loadFXML(fxml);

        Scene scene;

        if ("ticket".equals(fxml)) {
            scene = new Scene(root, 520, 760);   // Boarding pass size
        } else {
            scene = new Scene(root, 900, 600);   // Normal screens
        }

        stage.setScene(scene);
        stage.centerOnScreen();
    }

    // 🔥 USED WHEN CONTROLLER NEEDS FULL CONTROL
    public static void setScene(Scene scene) {
        stage.setScene(scene);
        stage.centerOnScreen();
    }



    // LOAD FXML SAFELY
    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader loader = new FXMLLoader(
                Main.class.getResource("/com/airline/" + fxml + ".fxml")
        );return loader.load();
    }public static void main(String[] args) {
        launch();
    }
}
