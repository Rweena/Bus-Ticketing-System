/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author PC
 */

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import utils.DBConnection;

public class TripDAO {
    private static final Object lock = new Object();
    
    public boolean updateTrip(Trip trip) {
    String sql = "UPDATE trips SET origin = ?, destination = ?, departure_time = ?, " +
                 "arrival_time = ?, travel_type = ?, available_seats = ?, base_price = ? " +
                 "WHERE trip_id = ?";
    try (Connection conn = DBConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setString(1, trip.getOrigin());
        stmt.setString(2, trip.getDestination());
        stmt.setTimestamp(3, Timestamp.valueOf(trip.getDepartureTime()));
        stmt.setTimestamp(4, Timestamp.valueOf(trip.getArrivalTime()));
        stmt.setString(5, trip.getTravelType());
        stmt.setInt(6, trip.getAvailableSeats());
        stmt.setDouble(7, trip.getBasePrice());
        stmt.setInt(8, trip.getTripId());

        int affectedRows = stmt.executeUpdate();
        return affectedRows > 0;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}

public boolean deleteTrip(int tripId) {
    String sql = "DELETE FROM trips WHERE trip_id = ?";
    try (Connection conn = DBConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setInt(1, tripId);
        int affectedRows = stmt.executeUpdate();
        return affectedRows > 0;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}
    
   public List<Trip> searchTrips(String origin, String destination, 
                              String date, String travelType) {
    List<Trip> trips = new ArrayList<>(); // <-- this must be here

    String sql = "SELECT * FROM trips WHERE origin LIKE ? AND destination LIKE ? " +
                 "AND TRUNC(departure_time) = TO_DATE(?, 'YYYY-MM-DD') " +
                 "AND travel_type = ? AND available_seats > 0 " +
                 "ORDER BY departure_time";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setString(1, "%" + origin + "%");
        stmt.setString(2, "%" + destination + "%");
        stmt.setString(3, date);
        stmt.setString(4, travelType);

        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            Trip trip = new Trip(
                rs.getInt("trip_id"),
                rs.getString("origin"),
                rs.getString("destination"),
                rs.getTimestamp("departure_time").toLocalDateTime(),
                rs.getTimestamp("arrival_time").toLocalDateTime(),
                rs.getString("travel_type"),
                rs.getInt("available_seats"),
                rs.getInt("bus_capacity"),
                rs.getDouble("base_price")
            );
            trips.add(trip); // <-- this line depends on the declaration above
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return trips;
}

    public Trip getTripById(int tripId) {
    System.out.println("DEBUG: Searching for trip ID: " + tripId);
    
    String sql = "SELECT * FROM trips WHERE trip_id = ?";
    
    try (Connection conn = DBConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {
        
        stmt.setInt(1, tripId);
        ResultSet rs = stmt.executeQuery();
        
        if (rs.next()) {
            System.out.println("DEBUG: Found trip - " + rs.getInt("trip_id"));
            new Trip(
    rs.getInt("trip_id"),
    rs.getString("origin"),
    rs.getString("destination"),
    rs.getTimestamp("departure_time").toLocalDateTime(),
    rs.getTimestamp("arrival_time").toLocalDateTime(),
    rs.getString("travel_type"),
    rs.getInt("available_seats"),
    rs.getInt("bus_capacity"),          // <- newly added field
    rs.getDouble("base_price")
);

        } else {
            System.out.println("DEBUG: No trip found with ID: " + tripId);
        }
    } catch (SQLException e) {
        System.err.println("ERROR in getTripById: " + e.getMessage());
        e.printStackTrace();
    }
    return null;
}

    public synchronized boolean checkSeatAvailability(int tripId, int requestedSeats) {
        String sql = "SELECT available_seats FROM trips WHERE trip_id = ? FOR UPDATE";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            conn.setAutoCommit(false);
            stmt.setInt(1, tripId);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                int available = rs.getInt("available_seats");
                if (available >= requestedSeats) {
                    updateSeats(tripId, available - requestedSeats, conn);
                    conn.commit();
                    return true;
                }
            }
            conn.rollback();
            return false;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    private void updateSeats(int tripId, int newSeatCount, Connection conn) 
        throws SQLException {
        String sql = "UPDATE trips SET available_seats = ? WHERE trip_id = ?";
        
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, newSeatCount);
            stmt.setInt(2, tripId);
            stmt.executeUpdate();
        }
    }

    public boolean addTrip(Trip trip) {
        String sql = "INSERT INTO trips (origin, destination, departure_time, " +
                    "arrival_time, travel_type, available_seats, base_price) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, 
                 Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setString(1, trip.getOrigin());
            stmt.setString(2, trip.getDestination());
            stmt.setTimestamp(3, Timestamp.valueOf(trip.getDepartureTime()));
            stmt.setTimestamp(4, Timestamp.valueOf(trip.getArrivalTime()));
            stmt.setString(5, trip.getTravelType());
            stmt.setInt(6, trip.getAvailableSeats());
            stmt.setDouble(7, trip.getBasePrice());
            
            int affectedRows = stmt.executeUpdate();
            
            if (affectedRows > 0) {
                try (ResultSet rs = stmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        trip.setTripId(rs.getInt(1));
                        return true;
                    }
                }
            }
            return false;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public int getActiveTripsCount() {
    int count = 0;
    String sql = "SELECT COUNT(*) FROM trips WHERE status = 'ACTIVE'";
    
    try (Connection conn = DBConnection.getConnection();  // Adjust this line to fit your connection setup
         PreparedStatement stmt = conn.prepareStatement(sql);
         ResultSet rs = stmt.executeQuery()) {

        if (rs.next()) {
            count = rs.getInt(1);
        }
    } catch (SQLException e) {
        e.printStackTrace();  // or use logger
    }

    return count;
}

}