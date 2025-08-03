/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;


/**
 *
 * @author PC
 */
public class TicketFactory {
    public static Ticket createTicket(Trip trip, String ticketType, String userCategory, String travelType) {
        Ticket ticket = new Ticket();
        ticket.setTripId(trip.getTripId());
        ticket.setTravelType(trip.getTravelType());
        ticket.setTicketType(ticketType);
        ticket.setUserCategory(userCategory);
        
        return ticket;
    }
}
