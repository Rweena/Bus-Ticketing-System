<%-- 
    Document   : userManagement
    Created on : [Current Date]
    Author     : PC
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List" %>
<%@page import="models.User" %>
<%@page import="jakarta.servlet.http.HttpServletRequest" %>

<!DOCTYPE html>
<html>
<head>
    <title>User Management</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/styles.css">
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <style>
        .user-table th:nth-child(1) { width: 5%; }
        .user-table th:nth-child(2) { width: 20%; }
        .user-table th:nth-child(3) { width: 15%; }
        .user-table th:nth-child(4) { width: 10%; }
        .user-table th:nth-child(5) { width: 10%; }
        .status-active { color: green; }
        .status-inactive { color: red; }
    </style>
</head>
<body>
    <%@ include file="../includes/navbar.jsp" %>
    
    <div class="container">
        <h1>User Management</h1>
        
        <% String error = (String) request.getAttribute("error");
           if (error != null) { %>
            <p class="error"><%= error %></p>
        <% } %>
        
        <div class="search-filter">
            <form action="${pageContext.request.contextPath}/admin/users" method="get">
                <input type="text" name="search" placeholder="Search by name or email" 
                       value="<%= request.getParameter("search") != null ? request.getParameter("search") : "" %>">
                <button type="submit">Search</button>
            </form>
        </div>
        
        <table class="data-table user-table">
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Name</th>
                    <th>Email</th>
                    <th>Type</th>
                    <th>Category</th>
                    <th>Status</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <% List<User> users = (List<User>) request.getAttribute("users");
                   if (users != null) {
                       for (User user : users) { %>
                        <tr>
                            <td><%= user.getId() %></td>
                            <td><%= user.getFirstName() %> <%= user.getLastName() %></td>
                            <td><%= user.getEmail() %></td>
                            <td><%= user.getUserType() %></td>
                            <td><%= user.getUserCategory() %></td>
                            <td class="<%= user.isActive() ? "status-active" : "status-inactive" %>">
                                <%= user.isActive() ? "Active" : "Inactive" %>
                            </td>
                            <td>
                                <a href="${pageContext.request.contextPath}/admin/editUser?id=<%= user.getId() %>">Edit</a>
                                <% if (user.isActive()) { %>
                                    <a href="${pageContext.request.contextPath}/admin/deactivateUser?id=<%= user.getId() %>"
                                       onclick="return confirm('Deactivate this user?')">Deactivate</a>
                                <% } else { %>
                                    <a href="${pageContext.request.contextPath}/admin/activateUser?id=<%= user.getId() %>"
                                       onclick="return confirm('Activate this user?')">Activate</a>
                                <% } %>
                            </td>
                        </tr>
                <%   }
                   } %>
            </tbody>
        </table>
    </div>
</body>
</html>
