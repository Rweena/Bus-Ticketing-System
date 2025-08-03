/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

/**
 *
 * @author PC
 */

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import models.Trip;
import models.TripDAO;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

@WebServlet("/admin/editTrip")
public class EditTripServlet extends HttpServlet {
    private TripDAO tripDAO;

    @Override
    public void init() {
        tripDAO = new TripDAO();
    }

    private LocalDateTime parseDateTime(String datetimeStr) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
            return LocalDateTime.parse(datetimeStr, formatter);
        } catch (DateTimeParseException e) {
            return null;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || !"ADMIN".equals(session.getAttribute("userType"))) {
            response.sendRedirect(request.getContextPath() + "/auth/login.jsp?error=Unauthorized");
            return;
        }

        int tripId = Integer.parseInt(request.getParameter("tripId"));
        String origin = request.getParameter("origin");
        String destination = request.getParameter("destination");
        String departureTimeStr = request.getParameter("departureTime");
        String arrivalTimeStr = request.getParameter("arrivalTime");
        String travelType = request.getParameter("travelType");
        int availableSeats = Integer.parseInt(request.getParameter("availableSeats"));
        double basePrice = Double.parseDouble(request.getParameter("basePrice"));

        LocalDateTime departureTime = parseDateTime(departureTimeStr);
        LocalDateTime arrivalTime = parseDateTime(arrivalTimeStr);

        if (departureTime == null || arrivalTime == null) {
            request.setAttribute("error", "Invalid date/time format. Use yyyy-MM-dd HH:mm");
            request.getRequestDispatcher("/admin/editTrip.jsp?tripId=" + tripId).forward(request, response);
            return;
        }

        Trip trip = new Trip();
        trip.setTripId(tripId);
        trip.setOrigin(origin);
        trip.setDestination(destination);
        trip.setDepartureTime(departureTime);
        trip.setArrivalTime(arrivalTime);
        trip.setTravelType(travelType);
        trip.setAvailableSeats(availableSeats);
        trip.setBasePrice(basePrice);

        boolean success = tripDAO.updateTrip(trip);

        if (success) {
            response.sendRedirect(request.getContextPath() + "/admin/trips.jsp?msg=TripUpdated");
        } else {
            request.setAttribute("error", "Failed to update trip.");
            request.getRequestDispatcher("/admin/editTrip.jsp?tripId=" + tripId).forward(request, response);
        }
    }
}
