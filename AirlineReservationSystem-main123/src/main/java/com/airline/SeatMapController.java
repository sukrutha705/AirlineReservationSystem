package com.airline;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Region;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class SeatMapController {

    @FXML
    private GridPane seatGrid;

    // 🔒 FLIGHT → BOOKED SEATS (LOGIC SAME, SCOPE CHANGED)
    private static final Map<String, Set<String>> flightSeatMap = new HashMap<>();

    // CURRENT FLIGHT CONTEXT
    private static String currentFlightNo;

    private String selectedSeat = null;

    // 🔥 SET FROM PrimaryController
    public static void setCurrentFlight(String flightNo) {
        currentFlightNo = flightNo;
    }

    private Set<String> getBookedSeats() {
        return flightSeatMap.computeIfAbsent(
                currentFlightNo, k -> new HashSet<>()
        );
    }

    @FXML
    public void initialize() {
        createSeats();
    }

    private void createSeats() {

        int rows = 6;
        String[] cols = {"A", "B", "C", "D", "E", "F"};

        for (int r = 0; r < rows; r++) {

            for (int c = 0; c < cols.length; c++) {

                String seatNo = (r + 1) + cols[c];
                Button seatBtn = new Button(seatNo);
                seatBtn.setPrefSize(60, 45);

                // 🎨 TYPE COLOR
                if (cols[c].equals("A") || cols[c].equals("F")) {
                    seatBtn.setText(seatNo + "\nW");
                    seatBtn.setStyle("-fx-background-color: #90CAF9;");
                } else if (cols[c].equals("B") || cols[c].equals("E")) {
                    seatBtn.setText(seatNo + "\nM");
                    seatBtn.setStyle("-fx-background-color: #FFF59D;");
                } else {
                    seatBtn.setText(seatNo + "\nA");
                    seatBtn.setStyle("-fx-background-color: #A5D6A7;");
                }

                // 🔒 ALREADY BOOKED (PER FLIGHT)
                if (getBookedSeats().contains(seatNo)) {
                    seatBtn.setDisable(true);
                    seatBtn.setStyle("-fx-background-color: #BDBDBD;");
                }

                // 🪑 SELECT SEAT
                seatBtn.setOnAction(e -> {
                    selectedSeat = seatNo;
                    seatBtn.setStyle("-fx-background-color: #66BB6A; -fx-font-weight: bold;");
                });

                // LEFT SIDE
                if (c <= 2) {
                    seatGrid.add(seatBtn, c, r);
                }

                // AISLE GAP
                if (c == 2) {
                    Region gap = new Region();
                    gap.setPrefWidth(30);
                    seatGrid.add(gap, 3, r);
                }

                // RIGHT SIDE
                if (c >= 3) {
                    seatGrid.add(seatBtn, c + 1, r);
                }
            }
        }
    }

    // ✅ CONFIRM SEAT → BOARDING PASS
    @FXML
    private void handleConfirmSeat() {

        if (selectedSeat == null) {
            showAlert("Please select a seat first.");
            return;
        }

        getBookedSeats().add(selectedSeat);

        try {
            FXMLLoader loader =
                    new FXMLLoader(Main.class.getResource("/com/airline/ticket.fxml"));

            Parent root = loader.load();

            TicketController controller = loader.getController();

            // TEMP FLIGHT (unchanged logic)
            Flight flight = new Flight(
                    currentFlightNo,
                    "Bangalore",
                    "Delhi",
                    "2026-01-10",
                    "Economy",
                    5200
            );

            controller.setTicketDetails(flight, selectedSeat);

            Scene scene = new Scene(root, 520, 760);
            Main.setScene(scene);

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
