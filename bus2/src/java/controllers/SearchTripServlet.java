package controllers;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import models.Trip;

@WebServlet("/SearchTripServlet")
public class SearchTripServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String origin = request.getParameter("origin");
        String destination = request.getParameter("destination");
        String date = request.getParameter("date");
        String type = request.getParameter("type");
        
        if (origin == null || origin.isEmpty() || destination == null || destination.isEmpty() 
                || date == null || date.isEmpty() || type == null || type.isEmpty()) {
            request.setAttribute("error", "All search fields are required");
            request.getRequestDispatcher("/user/searchTrips.jsp").forward(request, response);
            return;
        }
        
        List<Trip> trips = searchTrips(origin, destination, date, type);
        
        request.setAttribute("trips", trips);
        request.getRequestDispatcher("/user/searchTrips.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
    
        String origin = request.getParameter("origin");
        List<Trip> trips = new ArrayList<>();
        
        trips.add(new Trip(1, origin, "Chicago", "08:00 AM", "10:00 AM", "REGULAR", 20, (int) 25.0));
        trips.add(new Trip(2, origin, "Boston", "12:30 PM", "02:30 PM", "REGULAR", 15, (int) 30.0));
        
        request.getSession().setAttribute("trips", trips);
        request.setAttribute("trips", trips);
        request.getRequestDispatcher("/user/searchTrips.jsp").forward(request, response);
    }

    private List<Trip> searchTrips(String origin, String destination, String date, String type) {
        List<Trip> trips = new ArrayList<>();
        trips.add(new Trip(1, origin, destination, "08:00 AM", "10:00 AM", type, 20, (int) 25.0));
        trips.add(new Trip(2, origin, destination, "12:00 PM", "02:00 PM", type, 15, (int) 30.0));
        trips.add(new Trip(3, origin, destination, "06:00 PM", "08:00 PM", type, 10, (int) 35.0));
        return trips;
    }
}
