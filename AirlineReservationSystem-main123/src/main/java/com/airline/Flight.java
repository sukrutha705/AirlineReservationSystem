package com.airline;

public class Flight {

    private String flightNo;
    private String from;
    private String to;
    private String date;
    private String flightClass;
    private int price;

    public Flight(String flightNo, String from, String to,
                  String date, String flightClass, int price) {
        this.flightNo = flightNo;
        this.from = from;
        this.to = to;
        this.date = date;
        this.flightClass = flightClass;
        this.price = price;
    }

    public String getFlightNo() {
        return flightNo;
    }

    public String getFrom() {
        return from;
    }

    public String getTo() {
        return to;
    }

    public String getDate() {
        return date;
    }

    public String getFlightClass() {
        return flightClass;
    }

    public int getPrice() {
        return price;
    }

    // 🔥 ADD THIS SETTER
    public void setDate(String date) {
        this.date = date;
    }
}
