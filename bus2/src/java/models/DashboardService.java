/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import java.util.List;

/**
 *
 * @author PC
 */
public class DashboardService {
        
    private TripDAO tripDAO = new TripDAO();

    public int getActiveTripsCount() {
        return tripDAO.getActiveTripsCount();
    }

    public double getTodayRevenue() { return new TicketDAO().getTodayRevenue(); }
    public int getPendingTicketsCount() { return new TicketDAO().getPendingTicketsCount(); }
    public List<Ticket> getRecentTickets() { return new TicketDAO().getRecentTickets(); }

    
}
    
