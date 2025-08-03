/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;


/**
 *
 * @author PC
 */



import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Trip {
    private int tripId;
    private String origin;
    private String destination;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private String travelType;
    private int availableSeats;
    private int busCapacity;
    private double basePrice;

    // Full constructor with all fields
    public Trip(int tripId, String origin, String destination,
                LocalDateTime departureTime, LocalDateTime arrivalTime,
                String travelType, int availableSeats, int busCapacity, double basePrice) {
        this.tripId = tripId;
        this.origin = origin;
        this.destination = destination;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.travelType = travelType;
        this.availableSeats = availableSeats;
        this.busCapacity = busCapacity;
        this.basePrice = basePrice;
    }
public Trip(int tripId, String origin, String destination,
            LocalDateTime departureTime, LocalDateTime arrivalTime,
            String travelType, int availableSeats, double basePrice, int busCapacity) {
    this.tripId = tripId;
    this.origin = origin;
    this.destination = destination;
    this.departureTime = departureTime;
    this.arrivalTime = arrivalTime;
    this.travelType = travelType;
    this.availableSeats = availableSeats;
    this.basePrice = basePrice;
    this.busCapacity = busCapacity;
}

    // Constructor with string times
    public Trip(int tripId, String origin, String destination,
                String departure, String arrival,
                String travelType, int seatsAvailable, int busCapacity, double basePrice) {
        this(tripId, origin, destination,
             parseTime(departure),
             parseTime(arrival),
             travelType, seatsAvailable, busCapacity, basePrice);
    }

    // Overloaded constructor for mock/testing (default price = 50.0)
    public Trip(int tripId, String origin, String destination,
                String departureTime, String arrivalTime,
                String travelType, int availableSeats, int busCapacity) {
        this(tripId, origin, destination,
             parseTime(departureTime),
             parseTime(arrivalTime),
             travelType, availableSeats, busCapacity, 50.0);
    }

    private static LocalDateTime parseTime(String timeStr) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("hh:mm a");
            LocalTime time = LocalTime.parse(timeStr, formatter);
            return LocalDateTime.now()
                    .withHour(time.getHour())
                    .withMinute(time.getMinute())
                    .withSecond(0);
        } catch (Exception e) {
            System.err.println("Error parsing time: " + timeStr);
            return LocalDateTime.now();
        }
    }

    public Trip() {
        // Default constructor
    }

    // Getters and Setters
    public int getTripId() { return tripId; }
    public void setTripId(int tripId) { this.tripId = tripId; }

    public String getOrigin() { return origin; }
    public void setOrigin(String origin) { this.origin = origin; }

    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }

    public LocalDateTime getDepartureTime() { return departureTime; }
    public void setDepartureTime(LocalDateTime departureTime) { this.departureTime = departureTime; }

    public LocalDateTime getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(LocalDateTime arrivalTime) { this.arrivalTime = arrivalTime; }

    public String getTravelType() { return travelType; }
    public void setTravelType(String travelType) { this.travelType = travelType; }

    public int getAvailableSeats() { return availableSeats; }
    public void setAvailableSeats(int availableSeats) { this.availableSeats = availableSeats; }

    public int getBusCapacity() { return busCapacity; }
    public void setBusCapacity(int busCapacity) { this.busCapacity = busCapacity; }

    public double getBasePrice() { return basePrice; }
    public void setBasePrice(double basePrice) { this.basePrice = basePrice; }

    // Helpers for JSP (for datetime-local input formatting)
    public String getDepartureForInput() {
        return departureTime != null ? departureTime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm")) : "";
    }

    public String getArrivalForInput() {
        return arrivalTime != null ? arrivalTime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm")) : "";
    }

    public String getFormattedDeparture() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("hh:mm a");
        return departureTime.format(formatter);
    }
}
