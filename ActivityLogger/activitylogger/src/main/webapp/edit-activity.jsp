<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<%@ page import="com.al.model.ActivityModel, com.al.dao.ActivityDAO" %>
<%
    String currentUser = (String) session.getAttribute("username");
    if (currentUser == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    int activityId = Integer.parseInt(request.getParameter("id"));
    ActivityDAO dao = new ActivityDAO();
    ActivityModel activity = dao.getActivityById(activityId);

    // Check if logged-in user owns the activity
    if (!currentUser.equals(activity.getUsername())) {
        out.println("<h3 style='color:red;text-align:center;'>Unauthorized Access</h3>");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Edit Activity</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f9faff;
            padding: 50px;
            text-align: center;
        }

        textarea {
            width: 400px;
            height: 120px;
            padding: 10px;
            font-size: 14px;
            border-radius: 6px;
            border: 1px solid #ccc;
        }

        input[type="submit"] {
            margin-top: 20px;
            padding: 10px 24px;
            background: #0078d7;
            color: white;
            border: none;
            border-radius: 5px;
            cursor: pointer;
        }

        input[type="submit"]:hover {
            background: #005fa3;
        }
    </style>
</head>
<body>

    <h2>Edit Your Activity</h2>
    <form action="UpdateActivityController" method="post">
        <input type="hidden" name="id" value="<%= activity.getId() %>" />
        <textarea name="description" required><%= activity.getDescription() %></textarea><br>
        <input type="submit" value="Update Activity" />
    </form>

</body>
</html>