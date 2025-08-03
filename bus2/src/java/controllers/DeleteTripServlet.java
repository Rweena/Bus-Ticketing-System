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
import models.TripDAO;

import java.io.IOException;

@WebServlet("/admin/deleteTrip")
public class DeleteTripServlet extends HttpServlet {
    private TripDAO tripDAO;

    @Override
    public void init() {
        tripDAO = new TripDAO();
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

        boolean success = tripDAO.deleteTrip(tripId);

        if (success) {
            response.sendRedirect(request.getContextPath() + "/admin/trips.jsp?msg=TripDeleted");
        } else {
            request.setAttribute("error", "Failed to delete trip.");
            request.getRequestDispatcher("/admin/trips.jsp").forward(request, response);
        }
    }
}
