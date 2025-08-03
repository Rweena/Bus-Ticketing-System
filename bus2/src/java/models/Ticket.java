/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author PC
 */
import java.util.Date;

public class Ticket {
    private int id;
    private String ticketType;
    private String travelType;
    private String userCategory;
    private double price;
    private Date purchaseDate;
    private int tripId;
    private int userId;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTicketType() {
        return ticketType;
    }

    public void setTicketType(String ticketType) {
        this.ticketType = ticketType;
    }

    public String getTravelType() {
        return travelType;
    }

    public void setTravelType(String travelType) {
        this.travelType = travelType;
    }

    public String getUserCategory() {
        return userCategory;
    }

    public void setUserCategory(String userCategory) {
        this.userCategory = userCategory;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public Date getPurchaseDate() {
        return purchaseDate;
    }

    public void setPurchaseDate(Date purchaseDate) {
        this.purchaseDate = purchaseDate;
    }

    public int getTripId() {
        return tripId;
    }

    public void setTripId(int tripId) {
        this.tripId = tripId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }
    
   public double getFinalPrice() {
    double discount = 0.0;
    if ("STUDENT".equals(userCategory)) discount = 0.20;
    else if ("SENIOR".equals(userCategory)) discount = 0.30;
    return price * (1 - discount);
}
    
    // Optional: Add formatted date getter for JSP
    public String getFormattedPurchaseDate() {
        return new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm").format(purchaseDate);
    }

    public Ticket() {
    }
}