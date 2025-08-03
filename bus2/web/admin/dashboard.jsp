<%--
    Document   : dashboard
    Created on : May 23, 2025, 11:48:37 PM
    Author     : PC
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="models.Ticket" %>
<%@page import="java.util.List" %>
<%@page import="jakarta.servlet.http.HttpServletRequest" %>


<!DOCTYPE html>
<html>
<head>
    <title>Admin Dashboard</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/styles.css">
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <style>
        body { font-family: Arial, sans-serif; }
        .container { width: 90%; margin: 20px auto; }
        .stats-container { display: flex; gap: 20px; margin-bottom: 30px; }
        .stat-card { flex: 1; padding: 15px; background: #f5f5f5; border-radius: 5px; }
        .data-table { width: 100%; border-collapse: collapse; margin-top: 20px; }
        .data-table th, .data-table td { padding: 10px; border: 1px solid #ddd; }
        .data-table th { background-color: #4CAF50; color: white; }
        .error { color: red; text-align: center; }
    </style>
</head>
<body>
    <%@ include file="../includes/navbar.jsp" %>
    
    <div class="container">
        <h1>Admin Dashboard</h1>
        
        <% 
            String error = (String) request.getAttribute("error");
            if (error != null && !error.isEmpty()) {
        %>
            <p class="error"><%= error %></p>
        <% } %>
        
        <div class="stats-container">
            <div class="stat-card">
                <h3>Today's Revenue</h3>
                <p>$<%= request.getAttribute("dailyRevenue") != null ? request.getAttribute("dailyRevenue") : "0.00" %></p>
            </div>
            <div class="stat-card">
                <h3>Active Trips</h3>
                <p><%= request.getAttribute("activeTripsCount") != null ? request.getAttribute("activeTripsCount") : "0" %></p>
            </div>
            <div class="stat-card">
                <h3>Pending Tickets</h3>
                <p><%= request.getAttribute("pendingTicketsCount") != null ? request.getAttribute("pendingTicketsCount") : "0" %></p>
            </div>
        </div>
        
        <h2>Recent Purchases</h2>
        <table class="data-table">
            <thead>
                <tr>
                    <th>Ticket ID</th>
                    <th>User ID</th>
                    <th>Type</th>
                    <th>Price</th>
                    <th>Purchase Date</th>
                </tr>
            </thead>
            <tbody>
                <% 
                    List<Ticket> tickets = (List<Ticket>) request.getAttribute("recentTickets");
                    if (tickets != null) {
                        for (Ticket ticket : tickets) {
                %>
                    <tr>
                        <td><%= ticket.getId() %></td>
                        <td><%= ticket.getUserId() %></td>
                        <td><%= ticket.getTicketType() %></td>
                        <td>$<%= String.format("%.2f", ticket.getPrice()) %></td>
                        <td><%= ticket.getPurchaseDate() != null ? 
                              new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm").format(ticket.getPurchaseDate()) : 
                              "N/A" %></td>
                    </tr>
                <% 
                        }
                    } else {
                %>
                    <tr>
                        <td colspan="5" style="text-align: center;">No recent purchases found</td>
                    </tr>
                <% } %>
            </tbody>
        </table>
    </div>
</body>
</html>