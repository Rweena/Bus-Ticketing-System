/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utils;

/**
 *
 * @author PC
 */


import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class FareConfig {
    private static FareConfig instance;
    private final Map<String, Double> fareRules; // Key: "CITY_ONE_TRIP", Value: price
    
    private FareConfig() {
        // Load from database or web.xml
        this.fareRules = new ConcurrentHashMap<>();
        initializeFares();
    }
    
    public static synchronized FareConfig getInstance() {
        if (instance == null) {
            instance = new FareConfig();
        }
        return instance;
    }
    
    private void initializeFares() {
        // Sample prices (would normally come from DB)
        fareRules.put("CITY_ONE_TRIP", 10.00);
        fareRules.put("CITY_DAILY", 40.00);
        fareRules.put("INTERCITY_ONE_TRIP", 25.00);
        // ... other combinations
    }
    
    public double getBasePrice(String travelType, String ticketType) {
        String key = travelType + "_" + ticketType;
        return fareRules.getOrDefault(key, 0.0);
    }
}