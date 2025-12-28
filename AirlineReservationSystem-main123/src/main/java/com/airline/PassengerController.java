package com.airline;

import javafx.fxml.FXML;
import javafx.scene.control.*;

public class PassengerController {

    @FXML private TextField nameField;
    @FXML private TextField ageField;
    @FXML private ComboBox<String> genderBox;
    @FXML private TextField idField;
    @FXML private TextField phoneField;

    @FXML
    public void initialize() {
        genderBox.getItems().addAll("Male", "Female", "Other");
    }

    @FXML
    private void confirmBooking() {
        if (nameField.getText().isEmpty() || ageField.getText().isEmpty()) {
            alert("Error", "Please fill all required fields");
            alert("Booking Confirmed",
                    "Passenger: " + nameField.getText() +
                            "\nAge: " + ageField.getText() +
                            "\nGender: " + genderBox.getValue());


            return;
        }

        alert("Booking Confirmed",
                "Passenger: " + nameField.getText() +
                        "\nAge: " + ageField.getText() +
                        "\nGender: " + genderBox.getValue());
    }

    private void alert(String title, String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}
