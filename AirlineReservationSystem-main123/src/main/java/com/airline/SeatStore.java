package com.airline;

import java.util.*;

public class SeatStore {

    // FLIGHT_NO → LIST OF SEATS
    private static final Map<String, List<Seat>> seatMap = new HashMap<>();

    public static List<Seat> getSeats(String flightNo) {

        if (!seatMap.containsKey(flightNo)) {

            List<Seat> seats = new ArrayList<>();

            // 6 seats per row: A B C D E F
            for (int row = 1; row <= 5; row++) {
                seats.add(new Seat(row + "A")); // Window
                seats.add(new Seat(row + "B"));
                seats.add(new Seat(row + "C")); // Aisle
                seats.add(new Seat(row + "D")); // Aisle
                seats.add(new Seat(row + "E"));
                seats.add(new Seat(row + "F")); // Window
            }

            seatMap.put(flightNo, seats);
        }

        return seatMap.get(flightNo);
    }
}
