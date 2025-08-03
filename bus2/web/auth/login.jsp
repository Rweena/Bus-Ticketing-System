<%-- 
    Document   : login
    Created on : May 23, 2025, 11:48:37 PM
    Author     : PC
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="jakarta.servlet.http.HttpServletRequest" %>

<!DOCTYPE html>
<html>
<head>
    <title>Bus Ticketing System - Login</title>
    <meta charset="UTF-8">
    <style>
        body { font-family: Arial, sans-serif; background-color: #f5f5f5; }
        .container { width: 300px; margin: 100px auto; background: white; padding: 20px; border-radius: 5px; box-shadow: 0 0 10px rgba(0,0,0,0.1); }
        h2 { text-align: center; color: #333; }
        .error { color: red; text-align: center; }
        .form-group { margin-bottom: 15px; }
        label { display: block; margin-bottom: 5px; }
        input[type="text"], input[type="password"] { width: 100%; padding: 8px; box-sizing: border-box; }
        button { width: 100%; padding: 10px; background-color: #4CAF50; color: white; border: none; border-radius: 4px; cursor: pointer; }
        button:hover { background-color: #45a049; }
        .switch { text-align: center; margin-top: 10px; }
        .register-links { margin-top: 10px; text-align: center; }
        .register-links a { margin: 0 5px; text-decoration: none; color: #007BFF; }
    </style>
</head>
<body>
<div class="container">
    <h2>Login</h2>
    <% 
        String error = (String) request.getAttribute("error");
        if (error != null && !error.isEmpty()) {
    %>
        <p class="error"><%= error %></p>
    <% } %>
    
    <form action="<%= request.getContextPath() %>/LoginServlet" method="POST">
        <div class="form-group">
            <label for="email">Email:</label>
            <input type="text" id="email" name="email" required>
        </div>
        <div class="form-group">
            <label for="password">Password:</label>
            <input type="password" id="password" name="password" required>
        </div>
        <div class="form-group">
            <label><input type="checkbox" name="remember"> Remember me</label>
        </div>
        <button type="submit">Login</button>
    </form>
    
    <div class="switch">
        <p>Don't have an account? Register as 
            <a href="<%= request.getContextPath() %>/RegisterServlet?role=PASSENGER">Passenger</a> or 
            <a href="<%= request.getContextPath() %>/RegisterServlet?role=ADMIN">Admin</a>
        </p>
    </div>
</div>
</body>
</html>
