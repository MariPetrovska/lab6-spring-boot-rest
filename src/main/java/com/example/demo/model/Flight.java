package com.example.demo.model;

import java.time.LocalDateTime;

public class Flight {
    private long id;
    private String departure;
    private String arrival;
    private LocalDateTime departureDateTime;
    private LocalDateTime arrivalDateTime;
    private double price;
    private String flight_number;
    private LocalDateTime creation_date;

    public Flight() {
    }

    public Flight(long id,
                  String departure,
                  String arrival,
                  LocalDateTime departureDateTime,
                  LocalDateTime arrivalDateTime,
                  double price,
                  String flight_number,
                  LocalDateTime creation_date) {
        this.id = id;
        this.departure = departure;
        this.arrival = arrival;
        this.departureDateTime = departureDateTime;
        this.arrivalDateTime = arrivalDateTime;
        this.price = price;
        this.flight_number = flight_number;
        this.creation_date = creation_date;
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getDeparture() { return departure; }
    public void setDeparture(String departure) { this.departure = departure; }

    public String getArrival() { return arrival; }
    public void setArrival(String arrival) { this.arrival = arrival; }

    public LocalDateTime getDepartureDateTime() { return departureDateTime; }
    public void setDepartureDateTime(LocalDateTime departureDateTime) { this.departureDateTime = departureDateTime; }

    public LocalDateTime getArrivalDateTime() { return arrivalDateTime; }
    public void setArrivalDateTime(LocalDateTime arrivalDateTime) { this.arrivalDateTime = arrivalDateTime; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getFlight_number() { return flight_number; }
    public void setFlight_number(String flight_number) { this.flight_number = flight_number; }

    public LocalDateTime getCreation_date() { return creation_date; }
    public void setCreation_date(LocalDateTime creation_date) { this.creation_date = creation_date; }
}