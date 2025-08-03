<%-- 
    Document   : error
    Created on : May 24, 2025, 7:31:37 AM
    Author     : PC
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page isErrorPage="true" %>
<!DOCTYPE html>
<html>
<head>
    <title>Error</title>
    <style>
        body { font-family: Arial, sans-serif; padding: 20px; }
        .error-container { max-width: 800px; margin: 0 auto; }
        .error-message { color: #d9534f; padding: 15px; background: #f8d7da; }
    </style>
</head>
<body>
    <div class="error-container">
        <h1>Error Occurred</h1>
        <div class="error-message">
            <p>We're sorry, but an error has occurred.</p>
            <% if (exception != null) { %>
                <p><%= exception.getMessage() %></p>
            <% } %>
        </div>
        <a href="<%= request.getContextPath() %>/SearchTripServlet">Return to Home</a>
    </div>
</body>
</html>
