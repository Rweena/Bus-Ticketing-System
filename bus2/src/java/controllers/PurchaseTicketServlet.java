/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

/**
 *
 * @author PC
 */


import java.io.IOException;
import java.time.LocalTime;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.util.List;
import models.fare.*;
import models.*;
import utils.*;

@WebServlet("/PurchaseTicketServlet")
public class PurchaseTicketServlet extends HttpServlet {

    private static final String JSP_PATH = "/user/purchaseTicket.jsp";
    private static final String CONFIRMATION_PATH = "/user/purchaseConfirmation.jsp";

   protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
    
    // Get trips from session
    List<Trip> trips = (List<Trip>) request.getSession().getAttribute("trips");
    request.setAttribute("trips", trips);
    
    try {
        int tripId = Integer.parseInt(request.getParameter("tripId"));
        Trip selectedTrip = null;
        
        // Find the specific trip
        if (trips != null) {
            for (Trip trip : trips) {
                if (trip.getTripId() == tripId) {
                    selectedTrip = trip;
                    break;
                }
            } 
        }
        
        if (selectedTrip == null) {
            request.setAttribute("error", "Selected trip not found");
            request.getRequestDispatcher("/user/searchTrips.jsp").forward(request, response);
            return;
        }
        
        request.setAttribute("trip", selectedTrip);
        request.getRequestDispatcher("/user/purchaseTicket.jsp").forward(request, response);
        
    } catch (Exception e) {
        request.setAttribute("error", "Invalid trip selection");
        request.getRequestDispatcher("/user/searchTrips.jsp").forward(request, response);
    }
}
    

    @Override
protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

    HttpSession session = request.getSession();

    try {
        String action = request.getParameter("action");
        int tripId = Integer.parseInt(request.getParameter("tripId"));
        String ticketType = request.getParameter("ticketType");
        String userCategory = request.getParameter("userCategory");
        int quantity = Integer.parseInt(request.getParameter("quantity"));
        String travelType = request.getParameter("travelType");

        if (!validateInputs(ticketType, userCategory, quantity, request, response)) {
            return;
        }

        List<Trip> trips = (List<Trip>) session.getAttribute("trips");
        Trip trip = null;
        if (trips != null) {
            for (Trip t : trips) {
                if (t.getTripId() == tripId) {
                    trip = t;
                    break;
                }
            }
        }

        if (trip == null) {
            handleError(request, response, "The selected trip was not found.");
            return;
        }

        System.out.println("Trip base price: " + trip.getBasePrice());

        if ("purchase".equals(action)) {
            TripDAO tripDAO = new TripDAO();
            if (!tripDAO.checkSeatAvailability(tripId, quantity)) {
                handleError(request, response,
                        "Not enough seats available. Only " + trip.getAvailableSeats() + " seats remaining.");
                return;
            }
        }

        FareCalculationResult fare = calculateFare(trip, ticketType, userCategory, travelType, quantity);

        if ("calculate".equals(action)) {
            request.setAttribute("trip", trip);
            request.setAttribute("fare", fare);
            request.getRequestDispatcher(JSP_PATH).forward(request, response);
        } else if ("purchase".equals(action)) {
            Ticket ticket = TicketFactory.createTicket(trip, ticketType, userCategory, travelType);
            TicketDAO ticketDAO = new TicketDAO();
            boolean purchaseSuccess = ticketDAO.saveTicket(ticket, fare.getTotalFare(), quantity, session);

            if (purchaseSuccess) {
                session.setAttribute("lastPurchase", ticket);
                session.setAttribute("fareDetails", fare);
                request.getRequestDispatcher(CONFIRMATION_PATH).forward(request, response);
            } else {
                handleError(request, response, "Failed to complete the purchase. Please try again.");
            }
        }
    } catch (NumberFormatException e) {
        handleError(request, response, "Invalid input format. Please check your entries.");
    } catch (Exception e) {
        e.printStackTrace();
        handleError(request, response, "An unexpected error occurred: " + e.getMessage());
    }
}



    private boolean validateInputs(String ticketType, String userCategory, 
                                 int quantity, HttpServletRequest request, 
                                 HttpServletResponse response) 
        throws ServletException, IOException {
        
        if (quantity <= 0 || quantity > 10) {
            handleError(request, response, "Quantity must be between 1 and 10.");
            return false;
        }
        
        LocalTime now = LocalTime.now();
        if ("EVENING".equals(userCategory) && 
            (!"ONE_TRIP".equals(ticketType) || now.getHour() < 19)) {
            handleError(request, response, 
                      "Evening fares are only valid for one-trip tickets after 7 PM.");
            return false;
        }
        
        return true;
    }

    private FareCalculationResult calculateFare(Trip trip, String ticketType, 
                                              String userCategory, String travelType,
                                              int quantity) {
        
        double basePrice = trip.getBasePrice();
        FareCalculator calculator = FareCalculatorFactory.createCalculator(userCategory);
        double calculatedPrice = calculator.calculateFare(ticketType, basePrice) * quantity;
        
        double maxDiscount = basePrice * 0.5;
        if ((basePrice * quantity - calculatedPrice) > maxDiscount * quantity) {
            calculatedPrice = basePrice * quantity - maxDiscount * quantity;
        }
        
        return new FareCalculationResult(basePrice, calculatedPrice, quantity);
    }

    private void handleError(HttpServletRequest request, HttpServletResponse response, 
                           String errorMessage) throws ServletException, IOException {
        request.setAttribute("error", errorMessage);
        request.getRequestDispatcher(JSP_PATH).forward(request, response);
    }
}
