<%-- 
    Document   : reports
    Created on : [Current Date]
    Author     : PC
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List" %>
<%@page import="models.ReportItem" %>
<%@page import="jakarta.servlet.http.HttpServletRequest" %>

<!DOCTYPE html>
<html>
<head>
    <title>System Reports</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/styles.css">
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <style>
        .report-filters { background: #f9f9f9; padding: 20px; border-radius: 5px; }
        .summary-cards { display: flex; gap: 20px; margin: 20px 0; }
        .summary-card { flex: 1; padding: 15px; background: #f5f5f5; border-radius: 5px; }
        .chart-container { margin-top: 30px; height: 400px; }
    </style>
    <script src="https://cdn.jsdelivr.net/npm/chart.js"></script>
</head>
<body>
    <%@ include file="../includes/navbar.jsp" %>
    
    <div class="container">
        <h1>System Reports</h1>
        
        <div class="report-filters">
            <form action="${pageContext.request.contextPath}/admin/reports" method="get">
                <div class="form-row">
                    <div class="form-group">
                        <label>Date From:</label>
                        <input type="date" name="startDate" value="${param.startDate}">
                    </div>
                    <div class="form-group">
                        <label>Date To:</label>
                        <input type="date" name="endDate" value="${param.endDate}">
                    </div>
                    <div class="form-group">
                        <label>Report Type:</label>
                        <select name="reportType">
                            <option value="DAILY" ${param.reportType == 'DAILY' ? 'selected' : ''}>Daily</option>
                            <option value="WEEKLY" ${param.reportType == 'WEEKLY' ? 'selected' : ''}>Weekly</option>
                            <option value="MONTHLY" ${param.reportType == 'MONTHLY' ? 'selected' : ''}>Monthly</option>
                        </select>
                    </div>
                </div>
                <button type="submit">Generate Report</button>
            </form>
        </div>
        
        <div class="summary-cards">
            <div class="summary-card">
                <h3>Total Revenue</h3>
                <p>$<%= String.format("%.2f", request.getAttribute("totalRevenue") != null ? 
                    (Double) request.getAttribute("totalRevenue") : 0.0) %></p>
            </div>
            <div class="summary-card">
                <h3>Tickets Sold</h3>
                <p><%= request.getAttribute("totalTickets") != null ? request.getAttribute("totalTickets") : 0 %></p>
            </div>
            <div class="summary-card">
                <h3>Most Popular Route</h3>
                <p><%= request.getAttribute("popularRoute") != null ? request.getAttribute("popularRoute") : "N/A" %></p>
            </div>
        </div>
        
        <div class="chart-container">
            <canvas id="salesChart"></canvas>
        </div>
        
        <h2>Detailed Data</h2>
        <table class="data-table">
            <thead>
                <tr>
                    <th>Date</th>
                    <th>Ticket Type</th>
                    <th>Travel Type</th>
                    <th>Tickets Sold</th>
                    <th>Revenue</th>
                </tr>
            </thead>
            <tbody>
                <% List<ReportItem> reportData = (List<ReportItem>) request.getAttribute("reportData");
                   if (reportData != null) {
                       for (ReportItem item : reportData) { %>
                        <tr>
                            <td><%= new java.text.SimpleDateFormat("yyyy-MM-dd").format(item.getDate()) %></td>
                            <td><%= item.getTicketType() %></td>
                            <td><%= item.getTravelType() %></td>
                            <td><%= item.getQuantity() %></td>
                            <td>$<%= String.format("%.2f", item.getRevenue()) %></td>
                        </tr>
                <%   }
                   } else { %>
                    <tr>
                        <td colspan="5" style="text-align: center;">No data available. Generate a report.</td>
                    </tr>
                <% } %>
            </tbody>
        </table>
    </div>
    
    <script>
        const ctx = document.getElementById('salesChart').getContext('2d');
        const chartData = {
            labels: ${chartLabels != null ? chartLabels : "[]"},
            datasets: [{
                label: 'Ticket Sales Revenue',
                data: ${chartData != null ? chartData : "[]"},
                backgroundColor: 'rgba(75, 192, 192, 0.2)',
                borderColor: 'rgba(75, 192, 192, 1)',
                borderWidth: 1
            }]
        };
        
        new Chart(ctx, {
            type: 'bar',
            data: chartData,
            options: {
                responsive: true,
                maintainAspectRatio: false,
                scales: {
                    y: {
                        beginAtZero: true,
                        title: {
                            display: true,
                            text: 'Revenue ($)'
                        }
                    }
                }
            }
        });
    </script>
</body>
</html>