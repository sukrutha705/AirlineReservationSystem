package com.airline;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class BookingHistoryController {

    @FXML
    private TableView<Booking> historyTable;
    @FXML
    private TableColumn<Booking, String> colPNR;
    @FXML
    private TableColumn<Booking, String> colFlight;
    @FXML
    private TableColumn<Booking, String> colSeat;
    @FXML
    private TableColumn<Booking, String> colPassenger;
    @FXML
    private TableColumn<Booking, String> colTime;

    @FXML
    public void initialize() {

        colPNR.setCellValueFactory(new PropertyValueFactory<>("bookingId"));
        colSeat.setCellValueFactory(new PropertyValueFactory<>("seatNo"));
        colPassenger.setCellValueFactory(new PropertyValueFactory<>("passengerName"));
        colTime.setCellValueFactory(new PropertyValueFactory<>("bookingTime"));

        colFlight.setCellValueFactory(cell ->
                new javafx.beans.property.SimpleStringProperty(
                        cell.getValue().getFlight().getFlightNo()
                )
        );

        historyTable.setItems(
                FXCollections.observableArrayList(
                        BookingStore.getAllBookings()
                )
        );
    }

    @FXML
    private void handleBack() {
        try {
            Main.setRoot("primary");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}