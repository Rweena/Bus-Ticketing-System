/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models.fare;

/**
 *
 * @author PC
 */

public class FareRule {
    private int id;
    private String ruleName;
    private String userCategory;  // REGULAR, STUDENT, SENIOR, EVENING
    private String ticketType;    // ONE_TRIP, DAILY_PASS, etc. (nullable for category-wide rules)
    private String travelType;    // CITY, INTER_CITY (nullable for all travel types)
    private double discountPercentage;
    private boolean isTimeBased;
    private String startTime;     // HH:mm format (for time-based rules)
    private String endTime;       // HH:mm format (for time-based rules)
    private double maxDiscount;   // Maximum allowed discount (e.g., 50%)
    
    // Constructors
    public FareRule() {}
    
    public FareRule(int id, String ruleName, String userCategory, double discountPercentage, 
                   double maxDiscount) {
        this.id = id;
        this.ruleName = ruleName;
        this.userCategory = userCategory;
        this.discountPercentage = discountPercentage;
        this.maxDiscount = maxDiscount;
    }
    
    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getRuleName() {
        return ruleName;
    }

    public void setRuleName(String ruleName) {
        this.ruleName = ruleName;
    }

    public String getUserCategory() {
        return userCategory;
    }

    public void setUserCategory(String userCategory) {
        this.userCategory = userCategory;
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

    public double getDiscountPercentage() {
        return discountPercentage;
    }

    public void setDiscountPercentage(double discountPercentage) {
        this.discountPercentage = discountPercentage;
    }

    public boolean isTimeBased() {
        return isTimeBased;
    }

    public void setTimeBased(boolean isTimeBased) {
        this.isTimeBased = isTimeBased;
    }

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public double getMaxDiscount() {
        return maxDiscount;
    }

    public void setMaxDiscount(double maxDiscount) {
        this.maxDiscount = maxDiscount;
    }
    
    // Business logic methods
    public boolean appliesTo(String userCategory, String ticketType, String travelType) {
        // Check if this rule applies to the given parameters
        boolean categoryMatch = this.userCategory.equalsIgnoreCase(userCategory);
        boolean typeMatch = this.ticketType == null || this.ticketType.equalsIgnoreCase(ticketType);
        boolean travelMatch = this.travelType == null || this.travelType.equalsIgnoreCase(travelType);
        
        return categoryMatch && typeMatch && travelMatch;
    }
    
    public boolean isActiveNow() {
        if (!isTimeBased) return true;
        
        try {
            java.time.LocalTime now = java.time.LocalTime.now();
            java.time.LocalTime start = java.time.LocalTime.parse(startTime);
            java.time.LocalTime end = java.time.LocalTime.parse(endTime);
            
            if (start.isBefore(end)) {
                return !now.isBefore(start) && !now.isAfter(end);
            } else { // Overnight time range
                return !now.isBefore(start) || !now.isAfter(end);
            }
        } catch (Exception e) {
            return false;
        }
    }
}