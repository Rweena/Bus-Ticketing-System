<%-- 
    Document   : searchTrips
    Created on : May 23, 2025, 11:49:34 PM
    Author     : PC
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List, models.Trip, jakarta.servlet.http.HttpSession" %>
<%
    // Session check at the top
    HttpSession userSession = request.getSession(false);
    if (userSession == null || userSession.getAttribute("user") == null) {
        response.sendRedirect(request.getContextPath() + "/auth/login.jsp");
        return;
    }
    
if (userSession == null || !"PASSENGER".equals(userSession.getAttribute("role"))) {
    response.sendRedirect(request.getContextPath() + "/auth/login.jsp?error=Unauthorized");
    return;
}

    
    List<Trip> trips = (List<Trip>) request.getAttribute("trips");
%>
<!DOCTYPE html>
<html>
<head>
    <title>Search Trips - Debug View</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/styles.css">
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; }
        .container { max-width: 1200px; margin: 0 auto; }
        table { width: 100%; border-collapse: collapse; margin-top: 20px; }
        th, td { padding: 8px; text-align: left; border-bottom: 1px solid #ddd; }
        .action-btn { 
            display: inline-block; 
            padding: 6px 12px; 
            background-color: #4CAF50; 
            color: white; 
            text-decoration: none; 
            border-radius: 4px; 
        }
        .debug-info { 
            background: #f0f0f0; 
            padding: 15px; 
            margin-bottom: 20px; 
            border: 1px dashed #ccc; 
        }
    </style>
</head>
<body>
    <div class="container">
        

        <!-- Navigation -->
        <div style="margin-bottom: 20px;">
            <a href="<%= request.getContextPath() %>/SearchTripServlet">Home</a> |
            <a href="<%= request.getContextPath() %>/auth/logout.jsp">Logout</a>
        </div>
        
        <h1>Search Trips</h1>
        
        <!-- Search Form -->
        <form action="<%= request.getContextPath() %>/SearchTripServlet" method="POST">
            <div style="margin-bottom: 15px;">
                <label style="display: block; margin-bottom: 5px;">Origin:</label>
                <input type="text" name="origin" style="padding: 8px; width: 200px;" required>
            </div>
            <button type="submit">Search Trips</button>
        </form>

        <!-- Trip Results Table -->
        <% if (trips != null) { %>
            <% if (trips.isEmpty()) { %>
                <p style="margin-top: 20px;">No trips found matching your criteria.</p>
            <% } else { %>
                <table>
                    <thead>
                        <tr>
                            <th>Origin</th>
                            <th>Destination</th>
                            <th>Departure Time</th>
                            <th>Action</th>
                        </tr>
                    </thead>
                    <tbody>
                        <% for (Trip trip : trips) { %>
                            <tr>
                                <td><%= trip.getOrigin() %></td>
                                <td><%= trip.getDestination() %></td>
                                <td><%= trip.getFormattedDeparture() %></td>
                                <td>
                                    <a href="<%= request.getContextPath() %>/PurchaseTicketServlet?tripId=<%= trip.getTripId() %>" 
                                       class="action-btn">Book Now </a>
                                </td>
                            </tr>
                        <% } %>
                    </tbody>
                </table>
            <% } %>
        <% } else { %>
            <p style="margin-top: 20px;">No search results available. Please perform a search.</p>
        <% } %>
    </div>
</body>
</html>