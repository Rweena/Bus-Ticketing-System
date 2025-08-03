/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models.fare;

/**
 *
 * @author PC
 */


public class StudentFareCalculator implements FareCalculator {
    private static final double DISCOUNT = 0.20; // 20% discount
    
    @Override
    public double calculateFare(String ticketType, double basePrice) {
        return basePrice * (1 - DISCOUNT);
    }
}