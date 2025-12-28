package com.airline;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class TicketController {

    @FXML private Label flightNoLabel;
    @FXML private Label routeLabel;
    @FXML private Label dateLabel;
    @FXML private Label classLabel;
    @FXML private Label seatLabel;
    @FXML private Label priceLabel;

    /**
     * Called from SeatMapController after seat selection
     */
    public void setTicketDetails(Flight flight, String seatNo) {

        flightNoLabel.setText("Flight No: " + flight.getFlightNo());
        routeLabel.setText("Route: " + flight.getFrom() + " → " + flight.getTo());
        dateLabel.setText("Date: " + flight.getDate());
        classLabel.setText("Class: " + flight.getFlightClass());
        seatLabel.setText("Seat No: " + seatNo);
        priceLabel.setText("Price: ₹" + flight.getPrice());
        Booking booking = BookingStore.addBooking(
                flight,
                "Passenger",   // later replace with real name
                seatNo
        );

    }

    /**
     * Finish button → back to main search screen
     */
    @FXML
    private void handleFinish() {
        try {
            Main.setRoot("primary");
        } catch (Exception e) {
            showError();
        }
    }

    private void showError() {
        System.out.println("Unable to return to primary screen.");
    }
}
