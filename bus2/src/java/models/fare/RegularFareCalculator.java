/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models.fare;

/**
 *
 * @author PC
 */

public class RegularFareCalculator implements FareCalculator {
    @Override
    public double calculateFare(String ticketType, double basePrice) {
        return switch(ticketType) {
            case "DAILY"   -> basePrice * 5;
            case "WEEKLY"  -> basePrice * 25;
            case "MONTHLY" -> basePrice * 100;
            default        -> basePrice; // ONE_TRIP
        };
    }
}