<%-- 
    Document   : navbar
    Created on : May 24, 2025, 1:08:29 AM
    Author     : PC
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="jakarta.servlet.http.HttpServletRequest" %>

<%
    String role = (String) session.getAttribute("role");
    Object user = session.getAttribute("user");
    String contextPath = request.getContextPath();
%>

<nav class="navbar">
    <!-- Left-aligned navigation links -->
    <div class="nav-left">
        <% if ("ADMIN".equals(role)) { %>
            <a href="<%= contextPath %>/admin/manage-trips.jsp">Manage Trips</a>
            <a href="<%= contextPath %>/admin/fare-config.jsp">Fare Config</a>
            <a href="<%= contextPath %>/admin/reports.jsp">Reports</a>
        <% } else if ("PASSENGER".equals(role)) { %>
            <a href="<%= contextPath %>/user/searchTrips.jsp">Search Trips</a>
            <a href="<%= contextPath %>/user/purchaseHistory.jsp">My Tickets</a>
        <% } %>
    </div>

    <!-- Right-aligned user info and logout -->
    <div class="nav-right">
        <% if (user != null) { 
               String firstName = (String) session.getAttribute("firstName"); // or extract from user object if needed
        %>
            <span class="welcome-msg">Welcome, <%= firstName != null ? firstName : "User" %>!</span>
            <a href="<%= contextPath %>/LogoutServlet" class="logout-btn">Logout</a>
        <% } else { %>
            <a href="<%= contextPath %>/auth/login.jsp" class="login-btn">Login</a>
        <% } %>
    </div>
</nav>
