<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ page import="jakarta.servlet.http.HttpSession" %>
<%
    String username = (session != null) ? (String) session.getAttribute("username") : null;
    if (username == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Welcome</title>
    <style>
        body {
            font-family: 'Segoe UI', sans-serif;
            background: #f0f6fc;
            text-align: center;
            padding-top: 100px;
        }

        h1 {
            color: #333;
            margin-bottom: 20px;
        }

        .user {
            color: #0078d7;
        }

        .button-group {
            margin-top: 40px;
        }

        .button-group a {
            display: inline-block;
            margin: 0 15px;
            padding: 12px 24px;
            background: #0078d7;
            color: white;
            text-decoration: none;
            border-radius: 6px;
            transition: background 0.3s;
        }

        .button-group a:hover {
            background: #005fa3;
        }
    </style>
</head>
<body>

    <h1>Welcome, <span class="user"><%= username %></span>!</h1>
    <p>You're successfully logged in. What would you like to do next?</p>

    <div class="button-group">
        <a href="log-activity.jsp">Log a New Activity</a>
        <a href="dashboard">View All Activities</a>
        <a href="logout.jsp" class="btn" onclick="return confirm('Are you sure you want to logout?');">Logout</a>
    </div>

</body>
</html>