<%-- 
    Document   : configureFare
    Created on : May 23, 2025, 11:48:37 PM
    Author     : PC
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List" %>
<%@page import="models.fare.FareRule" %>
<%@page import="models.FareConfig" %>
<%@page import="jakarta.servlet.http.HttpServletRequest" %>

<%
    
    if (session == null || !"admin".equals(session.getAttribute("role"))) {
        response.sendRedirect(request.getContextPath() + "/auth/login.jsp?error=Unauthorized");
        return;
    }

    String error = (String) request.getAttribute("error");

    FareConfig fareConfig = FareConfig.getInstance();
    double cityFare = fareConfig != null ? fareConfig.getCityBaseFare() : 0.0;
    double interCityFare = fareConfig != null ? fareConfig.getInterCityBaseFare() : 0.0;

    List<FareRule> fareRules = (List<FareRule>) request.getAttribute("fareRules");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Fare Configuration</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/styles.css">
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <style>
        .form-container { background: #f9f9f9; padding: 20px; border-radius: 5px; }
        .rule-table { margin-top: 20px; width: 100%; border-collapse: collapse; }
        .rule-table th, .rule-table td { padding: 10px; border: 1px solid #ddd; }
        .rule-table th { background-color: #4CAF50; color: white; }
        .tab-container { margin-bottom: 20px; }
        .tab-button { padding: 10px 15px; background: #ddd; border: none; cursor: pointer; }
        .tab-button.active { background: #4CAF50; color: white; }
        .error { color: red; text-align: center; }
        .form-group { margin-bottom: 15px; }
    </style>
</head>
<body>
    <%@ include file="../includes/navbar.jsp" %>

    <div class="container">
        <h1>Fare Configuration</h1>

        <% if (error != null && !error.isEmpty()) { %>
            <p class="error"><%= error %></p>
        <% } %>

        <div class="tab-container">
            <button class="tab-button active" onclick="openTab(event, 'baseFares')">Base Fares</button>
            <button class="tab-button" onclick="openTab(event, 'discounts')">Discount Rules</button>
        </div>

        <!-- Base Fares Tab -->
        <div id="baseFares" class="tab-content">
            <div class="form-container">
                <h2>Update Base Fares</h2>
                <form action="<%= request.getContextPath() %>/admin/UpdateBaseFares" method="post">
                    <div class="form-group">
                        <label>City Base Fare:</label>
                        <input type="number" step="0.01" name="cityFare"
                               value="<%= String.format("%.2f", cityFare) %>" required>
                    </div>
                    <div class="form-group">
                        <label>Inter-City Base Fare:</label>
                        <input type="number" step="0.01" name="interCityFare"
                               value="<%= String.format("%.2f", interCityFare) %>" required>
                    </div>
                    <button type="submit">Save Changes</button>
                </form>
            </div>
        </div>

        <!-- Discount Rules Tab -->
        <div id="discounts" class="tab-content" style="display:none;">
            <table class="rule-table">
                <thead>
                    <tr>
                        <th>User Category</th>
                        <th>Discount %</th>
                        <th>Max Discount</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <% if (fareRules != null && !fareRules.isEmpty()) {
                        for (FareRule rule : fareRules) { %>
                            <tr>
                                <td><%= rule.getUserCategory() %></td>
                                <td><%= rule.getDiscountPercentage() %>%</td>
                                <td><%= rule.getMaxDiscount() %>%</td>
                                <td>
                                    <a href="<%= request.getContextPath() %>/admin/EditFareRule?id=<%= rule.getId() %>">Edit</a>
                                </td>
                            </tr>
                    <%   }
                       } else { %>
                        <tr>
                            <td colspan="4">No fare rules found</td>
                        </tr>
                    <% } %>
                </tbody>
            </table>
        </div>
    </div>

    <script>
        function openTab(event, tabName) {
            const tabs = document.getElementsByClassName("tab-content");
            for (let tab of tabs) {
                tab.style.display = "none";
            }
            document.getElementById(tabName).style.display = "block";

            const buttons = document.getElementsByClassName("tab-button");
            for (let button of buttons) {
                button.classList.remove("active");
            }
            event.currentTarget.classList.add("active");
        }
    </script>
</body>
</html>
