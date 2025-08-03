/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models.fare;

/**
 *
 * @author PC
 */
public class FareCalculationResult {
    private final double basePrice;
    private final double totalFare;
    private final int quantity;
    
    public FareCalculationResult(double basePrice, double totalFare, int quantity) {
        this.basePrice = basePrice;
        this.totalFare = totalFare;
        this.quantity = quantity;
    }
    public double getDiscountPercentage() {
        if (basePrice == 0) return 0;
        return ((basePrice * quantity - totalFare) / (basePrice * quantity)) * 100;
    }
    // Getters
    public double getBasePrice() { return basePrice; }
    public double getTotalFare() { return totalFare; }
    public int getQuantity() { return quantity; }
}