<%-- 
    Document   : manageTrips
    Created on : [Current Date]
    Author     : PC
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List" %>
<%@page import="models.Trip" %>
<%@page import="jakarta.servlet.http.HttpServletRequest" %>

<!DOCTYPE html>
<html>
<head>
    <title>Manage Trips</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/styles.css">
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <style>
        .trip-form { background: #f9f9f9; padding: 20px; border-radius: 5px; margin-bottom: 20px; }
        .search-filter { margin-bottom: 20px; }
        .action-links a { margin-right: 10px; }
    </style>
</head>
<body>
    <%@ include file="../includes/navbar.jsp" %>
    
    <div class="container">
        <h1>Manage Trips</h1>
        
        <% String error = (String) request.getAttribute("error");
           if (error != null) { %>
            <p class="error"><%= error %></p>
        <% } %>
        
        <div class="trip-form">
            <h2><%= request.getParameter("edit") != null ? "Edit Trip" : "Add New Trip" %></h2>
            <form action="${pageContext.request.contextPath}/admin/<%= request.getParameter("edit") != null ? "updateTrip" : "addTrip" %>" method="post">
                <% if (request.getParameter("edit") != null) { %>
                    <input type="hidden" name="tripId" value="${trip.id}">
                <% } %>
                
                <div class="form-row">
                    <div class="form-group">
                        <label>Origin:</label>
                        <input type="text" name="origin" value="${trip.origin}" required>
                    </div>
                    <div class="form-group">
                        <label>Destination:</label>
                        <input type="text" name="destination" value="${trip.destination}" required>
                    </div>
                </div>
                
                <div class="form-row">
                    <div class="form-group">
                        <label>Departure Time:</label>
                       <input type="datetime-local" name="departureTime" value="${trip.departureForInput}" required>
                    </div>
                    <div class="form-group">
                        <label>Arrival Time:</label>
                        <input type="datetime-local" name="arrivalTime" value="${trip.arrivalTime}" required>
                    </div>
                </div>
                
                <div class="form-row">
                    <div class="form-group">
                        <label>Travel Type:</label>
                        <select name="travelType" required>
                            <option value="CITY" ${trip.travelType == 'CITY' ? 'selected' : ''}>City</option>
                            <option value="INTER_CITY" ${trip.travelType == 'INTER_CITY' ? 'selected' : ''}>Inter-City</option>
                        </select>
                    </div>
                    <div class="form-group">
                        <label>Bus Capacity:</label>
                        <input type="number" name="busCapacity" min="1" value="${trip.busCapacity}" required>
                    </div>
                    <div class="form-group">
                        <label>Base Price:</label>
                        <input type="number" step="0.01" name="basePrice" min="0" value="${trip.basePrice}" required>
                    </div>
                </div>
                
                <button type="submit"><%= request.getParameter("edit") != null ? "Update" : "Add" %> Trip</button>
            </form>
        </div>
        
        <div class="search-filter">
            <form action="${pageContext.request.contextPath}/admin/manageTrips" method="get">
                <input type="text" name="search" placeholder="Search by origin/destination">
                <button type="submit">Search</button>
            </form>
        </div>
        
        <table class="data-table">
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Route</th>
                    <th>Departure</th>
                    <th>Arrival</th>
                    <th>Type</th>
                    <th>Seats</th>
                    <th>Price</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <% List<Trip> trips = (List<Trip>) request.getAttribute("trips");
                   if (trips != null) {
                       for (Trip trip : trips) { %>
                        <tr>
                            <td><%= trip.getTripId() %></td>
                            <td><%= trip.getOrigin() %> → <%= trip.getDestination() %></td>
                            <td><%= new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm").format(trip.getDepartureTime()) %></td>
                            <td><%= new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm").format(trip.getArrivalTime()) %></td>
                            <td><%= trip.getTravelType() %></td>
                            <td><%= trip.getAvailableSeats() %>/<%= trip.getBusCapacity() %></td>
                            <td>$<%= String.format("%.2f", trip.getBasePrice()) %></td>
                            <td class="action-links">
                                <a href="${pageContext.request.contextPath}/admin/manageTrips?edit=true&id=<%= trip.getTripId() %>">Edit</a>
                                <a href="${pageContext.request.contextPath}/admin/deleteTrip?id=<%= trip.getTripId() %>" 
                                   onclick="return confirm('Delete this trip?')">Delete</a>
                            </td>
                        </tr>
                <%   }
                   } %>
            </tbody>
        </table>
    </div>
</body>
</html>