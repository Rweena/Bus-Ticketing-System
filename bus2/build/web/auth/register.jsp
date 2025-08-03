<%-- 
    Document   : register
    Created on : May 24, 2025, 1:33:37 AM
    Author     : PC
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="jakarta.servlet.http.HttpServletRequest" %>

<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>User Registration</title>
</head>
<body>
<%
    String userRole = (String) request.getAttribute("userRole");
    if (userRole == null) userRole = "PASSENGER"; // default
%>

<h2>Register as <%= userRole.equals("ADMIN") ? "Admin" : "Passenger" %></h2>

<% if (request.getAttribute("error") != null) { %>
    <p style="color:red"><%= request.getAttribute("error") %></p>
<% } %>

<form method="post" action="<%= request.getContextPath() %>/RegisterServlet">
    <input type="hidden" name="role" value="<%= userRole %>"/>
    <label>Username:</label><br>
    <input type="text" name="username" required /><br><br>

    <label>Password:</label><br>
    <input type="password" name="password" required /><br><br>

    <label>Email:</label><br>
    <input type="email" name="email" required /><br><br>

    <label>First Name:</label><br>
    <input type="text" name="firstName" required /><br><br>

    <label>Last Name:</label><br>
    <input type="text" name="lastName" required /><br><br>

    <button type="submit">Register</button>
</form>

<p>Already have an account? <a href="<%= request.getContextPath() %>/auth/login.jsp">Login here</a></p>
</body>
</html>
