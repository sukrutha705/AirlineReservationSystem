package com.airline;

import java.time.LocalDateTime;

public class Booking {

    private final String bookingId;
    private final Flight flight;
    private final String passengerName;
    private final String seatNo;
    private final LocalDateTime bookingTime;

    public Booking(String bookingId, Flight flight,
                   String passengerName, String seatNo) {
        this.bookingId = bookingId;
        this.flight = flight;
        this.passengerName = passengerName;
        this.seatNo = seatNo;
        this.bookingTime = LocalDateTime.now();
    }

    public String getBookingId() {
        return bookingId;
    }

    public Flight getFlight() {
        return flight;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public String getSeatNo() {
        return seatNo;
    }

    public LocalDateTime getBookingTime() {
        return bookingTime;
    }
}
