package com.airline;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class BookingStore {

    private static final List<Booking> BOOKINGS = new ArrayList<>();

    public static Booking addBooking(Flight flight,
                                     String passengerName,
                                     String seatNo) {

        String bookingId = "PNR-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();

        Booking booking = new Booking(
                bookingId,
                flight,
                passengerName,
                seatNo
        );

        BOOKINGS.add(booking);
        return booking;
    }

    public static List<Booking> getAllBookings() {
        return BOOKINGS;
    }
}
