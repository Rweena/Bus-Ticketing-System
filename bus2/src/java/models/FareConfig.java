/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author PC
 */

public class FareConfig {
    private static FareConfig instance;
    
    // Base fare configuration
    private double cityBaseFare;
    private double interCityBaseFare;
    
    // Private constructor to prevent instantiation
    private FareConfig() {
        // Initialize with default values or load from database
        this.cityBaseFare = 2.50;  // Default city fare
        this.interCityBaseFare = 10.00;  // Default inter-city fare
    }
    
    // Thread-safe singleton instance getter
    public static synchronized FareConfig getInstance() {
        if (instance == null) {
            instance = new FareConfig();
        }
        return instance;
    }
    
    // Getters
    public double getCityBaseFare() {
        return cityBaseFare;
    }
    
    public double getInterCityBaseFare() {
        return interCityBaseFare;
    }
    
    // Setters
    public void setCityBaseFare(double cityBaseFare) {
        if (cityBaseFare >= 0) {
            this.cityBaseFare = cityBaseFare;
            // Here you would typically persist to database
        }
    }
    
    public void setInterCityBaseFare(double interCityBaseFare) {
        if (interCityBaseFare >= 0) {
            this.interCityBaseFare = interCityBaseFare;
            // Here you would typically persist to database
        }
    }
    
    // Optional: Load configuration from database
    public void loadFromDatabase() {
        // Implementation would query your fare_config table
        // and set the base fares
    }
    
    // Optional: Save configuration to database
    public void saveToDatabase() {
        // Implementation would update your fare_config table
        // with the current base fares
    }
}
