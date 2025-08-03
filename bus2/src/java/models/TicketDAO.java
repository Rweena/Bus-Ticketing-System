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
import jakarta.servlet.http.HttpSession;
import java.util.ArrayList;
import java.util.List;
import utils.DBConnection;

public class TicketDAO {
    public boolean saveTicket(Ticket ticket, double totalFare, 
                            int quantity, HttpSession session) {
        String sql = "INSERT INTO tickets (trip_id, user_id, ticket_type, " +
                    "travel_type, price, quantity) VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, ticket.getTripId());
            stmt.setInt(2, (Integer)session.getAttribute("userId"));
            stmt.setString(3, ticket.getTicketType());
            stmt.setString(4, ticket.getTravelType());
            stmt.setDouble(5, totalFare);
            stmt.setInt(6, quantity);
            
            int rows = stmt.executeUpdate();
            return rows > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    public double getTodayRevenue() {
    String sql = "SELECT SUM(price * quantity) FROM tickets WHERE TRUNC(purchase_date) = TRUNC(SYSDATE)";
    try (Connection conn = DBConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql);
         ResultSet rs = stmt.executeQuery()) {
        if (rs.next()) return rs.getDouble(1);
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return 0.0;
}
public int getPendingTicketsCount() {
    String sql = "SELECT COUNT(*) FROM tickets WHERE status = 'PENDING'";
    try (Connection conn = DBConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql);
         ResultSet rs = stmt.executeQuery()) {
        if (rs.next()) return rs.getInt(1);
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return 0;
}

public List<Ticket> getRecentTickets() {
    List<Ticket> tickets = new ArrayList<>();
    String sql = "SELECT * FROM tickets ORDER BY purchase_date DESC FETCH FIRST 10 ROWS ONLY";
    
    try (Connection conn = DBConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql);
         ResultSet rs = stmt.executeQuery()) {
        
        while (rs.next()) {
            Ticket t = new Ticket();
            t.setId(rs.getInt("id"));
            t.setUserId(rs.getInt("user_id"));
            t.setTicketType(rs.getString("ticket_type"));
            t.setPrice(rs.getDouble("price"));
            t.setPurchaseDate(rs.getTimestamp("purchase_date"));
            tickets.add(t);
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return tickets;
}
}
