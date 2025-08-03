<%-- 
    Document   : purchaseTicket
    Created on : May 23, 2025, 11:49:34 PM
    Author     : PC
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="models.Trip, models.fare.FareCalculationResult, jakarta.servlet.http.HttpSession" %>

<%
    HttpSession userSession = request.getSession(false);
    if (userSession == null || userSession.getAttribute("user") == null) {
        response.sendRedirect(request.getContextPath() + "/auth/login.jsp");
        return;
    }
    
    Trip trip = (Trip) request.getAttribute("trip");
    FareCalculationResult fare = (FareCalculationResult) request.getAttribute("fare");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Purchase Ticket</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/styles.css">
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 20px;
        }
        .container {
            max-width: 800px;
            margin: 0 auto;
        }
        .form-group {
            margin-bottom: 15px;
        }
        label {
            display: block;
            margin-bottom: 5px;
            font-weight: bold;
        }
        select, input {
            padding: 8px;
            width: 100%;
            max-width: 300px;
        }
        button {
            padding: 10px 15px;
            background-color: #4CAF50;
            color: white;
            border: none;
            border-radius: 4px;
            cursor: pointer;
        }
        .fare-summary {
            background: #f8f9fa;
            padding: 15px;
            border-radius: 5px;
            margin-top: 20px;
        }
        .nav-links {
            margin-bottom: 20px;
        }
        .error {
            color: red;
            margin-bottom: 15px;
        }
    </style>
</head>
<body>
    <div class="container">
        <div class="nav-links">
            <a href="<%= request.getContextPath() %>/SearchTripServlet">Back to Search</a> |
            <a href="<%= request.getContextPath() %>/auth/logout.jsp">Logout</a>
        </div>
        
        <% if (request.getAttribute("error") != null) { %>
            <div class="error">
                <%= request.getAttribute("error") %>
            </div>
        <% } %>
        
        <h1>Purchase Ticket</h1>
        
        <% if (trip != null) { %>
            <form action="<%= request.getContextPath() %>/PurchaseTicketServlet" method="POST">
                <input type="hidden" name="tripId" value="<%= trip.getTripId() %>">
                <input type="hidden" name="travelType" value="<%= trip.getTravelType() %>">
                
                <div class="form-group">
                    <label for="ticketType">Ticket Type:</label>
                    <select id="ticketType" name="ticketType" required>
                        <option value="One Way">One Way</option>
                        <option value="Daily Pass">Daily Pass</option>
                        <option value="Weekly Pass">Weekly Pass</option>
                        <option value="Monthly Pass">Monthly Pass</option>
                    </select>
                </div>
                
                <div class="form-group">
                    <label for="userCategory">Passenger Type:</label>
                    <select id="userCategory" name="userCategory" required>
                        <option value="REGULAR">Regular</option>
                        <option value="STUDENT">Student</option>
                        <option value="SENIOR">Senior Citizen</option>
                        <option value="EVENING">Evening Special</option>
                    </select>
                </div>
                
                <div class="form-group">
                    <label for="quantity">Quantity:</label>
                    <input type="number" id="quantity" name="quantity" min="1" max="10" value="1" required>
                </div>
                
                <div class="form-group">
                    <button type="submit" name="action" value="calculate">Calculate Fare</button>
                    <button type="submit" name="action" value="purchase">Purchase Now</button>
                </div>
            </form>
        <% } else { %>
            <p>No trip information available. Please search for trips first.</p>
        <% } %>

        <% if (fare != null && trip != null) { %>
            <div class="fare-summary">
                <h2>Fare Summary</h2>
                <p><strong>Route:</strong> <%= trip.getOrigin() %> to <%= trip.getDestination() %></p>
                <p><strong>Departure:</strong> <%= trip.getFormattedDeparture() %></p>
                <p><strong>Base Price:</strong> $<%= String.format("%.2f", trip.getBasePrice()) %></p>
                <p><strong>Discount Applied:</strong> <%= fare.getDiscountPercentage() %>%</p>
                <p><strong>Total for <%= fare.getQuantity() %> tickets:</strong> $<%= String.format("%.2f", fare.getTotalFare()) %></p>
            </div>
        <% } %>
    </div>
</body>
</html>
