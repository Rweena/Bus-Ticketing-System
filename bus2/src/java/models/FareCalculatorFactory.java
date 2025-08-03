/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import models.fare.FareCalculator;
import models.fare.*;

/**
 *
 * @author PC
 */

public class FareCalculatorFactory {
    public static FareCalculator createCalculator(String userCategory) {
        return switch(userCategory.toUpperCase()) {
            case "STUDENT" -> new StudentFareCalculator();
            case "SENIOR"  -> new SeniorFareCalculator();
            default        -> new RegularFareCalculator(); // REGULAR or unknown
        };
    }
}
