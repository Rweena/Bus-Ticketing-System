<%-- 
    Document   : logout
    Created on : May 24, 2025, 8:16:10 AM
    Author     : PC
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="jakarta.servlet.http.HttpSession" %>
<%
    // 1. Get existing session (don't create new one)
   
    
    // 2. Invalidate if exists
    if (session != null) {
        session.invalidate();
    }
    
    // 3. Redirect to login page
    response.sendRedirect(request.getContextPath() + "/auth/login.jsp");
%>
