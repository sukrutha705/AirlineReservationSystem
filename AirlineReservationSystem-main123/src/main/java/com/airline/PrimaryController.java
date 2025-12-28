package com.airline;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

public class PrimaryController {

    // SEARCH INPUTS
    @FXML private ComboBox<String> fromBox;
    @FXML private ComboBox<String> toBox;
    @FXML private DatePicker datePicker;
    @FXML private ComboBox<String> classBox;

    // TABLE
    @FXML private TableView<Flight> flightTable;
    @FXML private TableColumn<Flight, String> colFlight;
    @FXML private TableColumn<Flight, String> colFrom;
    @FXML private TableColumn<Flight, String> colTo;
    @FXML private TableColumn<Flight, String> colDate;
    @FXML private TableColumn<Flight, String> colClass;
    @FXML private TableColumn<Flight, Integer> colPrice;

    private Flight selectedFlight;

    // 🔥 INITIALIZE
    @FXML
    public void initialize() {

        // TABLE MAPPING
        colFlight.setCellValueFactory(new PropertyValueFactory<>("flightNo"));
        colFrom.setCellValueFactory(new PropertyValueFactory<>("from"));
        colTo.setCellValueFactory(new PropertyValueFactory<>("to"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("date"));
        colClass.setCellValueFactory(new PropertyValueFactory<>("flightClass"));
        colPrice.setCellValueFactory(new PropertyValueFactory<>("price"));

        // FROM / TO CITIES
        ObservableList<String> cities = FXCollections.observableArrayList(
                "Bangalore",
                "Delhi",
                "Mumbai",
                "Chennai",
                "Hyderabad",
                "Kolkata",
                "Pune",
                "Kochi"
        );

        fromBox.setItems(cities);
        toBox.setItems(cities);

        // CLASS
        classBox.setItems(FXCollections.observableArrayList(
                "Economy",
                "Business"
        ));
        classBox.getSelectionModel().selectFirst();

        // DATE — BLOCK PAST
        datePicker.setDayCellFactory(picker -> new DateCell() {
            @Override
            public void updateItem(LocalDate date, boolean empty) {
                super.updateItem(date, empty);
                setDisable(empty || date.isBefore(LocalDate.now()));
            }
        });

        // FLIGHT SELECTION
        flightTable.getSelectionModel()
                .selectedItemProperty()
                .addListener((obs, oldVal, newVal) -> selectedFlight = newVal);

        System.out.println("PrimaryController initialized");
    }
    @FXML
    private void handleHistory() {
        try {
            Main.setRoot("booking_history");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 🔥 SEARCH FLIGHTS
    @FXML
    private void handleSearch() {

        if (fromBox.getValue() == null || toBox.getValue() == null) {
            showAlert("Please select both From and To cities");
            return;
        }

        if (fromBox.getValue().equals(toBox.getValue())) {
            showAlert("From and To cities cannot be the same");
            return;
        }

        String from = fromBox.getValue();
        String to = toBox.getValue();
        String date = datePicker.getValue() != null
                ? datePicker.getValue().toString()
                : LocalDate.now().plusDays(1).toString();

        // 🔥 MASTER FLIGHT DATABASE
        ObservableList<Flight> allFlights = FXCollections.observableArrayList(

                // Bangalore routes
                new Flight("AI-101", "Bangalore", "Delhi", date, "Economy", 5200),
                new Flight("6E-202", "Bangalore", "Mumbai", date, "Economy", 4800),
                new Flight("UK-303", "Bangalore", "Chennai", date, "Business", 6500),

                // Delhi routes
                new Flight("AI-404", "Delhi", "Mumbai", date, "Economy", 5100),
                new Flight("AI-405", "Delhi", "Kolkata", date, "Business", 7200),
                new Flight("6E-406", "Delhi", "Hyderabad", date, "Economy", 5600),

                // Mumbai routes
                new Flight("6E-501", "Mumbai", "Chennai", date, "Economy", 4900),
                new Flight("SG-601", "Mumbai", "Pune", date, "Economy", 4200),

                // Chennai routes
                new Flight("UK-701", "Chennai", "Bangalore", date, "Economy", 4300),
                new Flight("AI-702", "Chennai", "Kochi", date, "Business", 6900),

                // Hyderabad routes
                new Flight("6E-801", "Hyderabad", "Pune", date, "Economy", 4600),
                new Flight("AI-802", "Hyderabad", "Delhi", date, "Business", 7800),

                // Kolkata routes
                new Flight("AI-901", "Kolkata", "Delhi", date, "Economy", 5800),
                new Flight("6E-902", "Kolkata", "Mumbai", date, "Economy", 6000)
        );

        // 🔥 FILTER BY ROUTE
        ObservableList<Flight> result = FXCollections.observableArrayList();

        for (Flight f : allFlights) {
            if (f.getFrom().equals(from) && f.getTo().equals(to)) {
                result.add(f);
            }
        }

        if (result.isEmpty()) {
            showAlert("No flights available for this route");
            flightTable.getItems().clear();
            return;
        }

        flightTable.setItems(result);
    }

    // 🔥 BOOK → SEAT MAP
    @FXML
    private void handleBook() {

        if (selectedFlight == null) {
            showAlert("Please select a flight first");
            return;
        }

        try {
            // 🔥 PASS FLIGHT CONTEXT (NO LOGIC CHANGE)
            SeatMapController.setCurrentFlight(
                    selectedFlight.getFlightNo()
            );

            Main.setRoot("seatmap");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    // 🔥 LOGOUT
    @FXML
    private void handleLogout() {
        try {
            Main.setRoot("login");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void showAlert(String msg) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}
