<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<%@ page import="jakarta.servlet.http.HttpSession" %>
<%
    String username = (String) session.getAttribute("username");
    if (username == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <title>Log New Activity</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f5f9ff;
            display: flex;
            flex-direction: column;
            align-items: center;
            padding-top: 80px;
        }
        h2 {
            color: #333;
            margin-bottom: 30px;
        }
        textarea {
            width: 400px;
            height: 120px;
            padding: 10px;
            font-size: 14px;
            border-radius: 6px;
            border: 1px solid #ccc;
            resize: none;
        }
        input[type="submit"] {
            margin-top: 20px;
            padding: 10px 24px;
            background: #0078d7;
            color: #fff;
            border: none;
            font-weight: bold;
            border-radius: 5px;
            cursor: pointer;
        }
        input[type="submit"]:hover {
            background: #005fa3;
        }
    </style>
</head>
<body>

<h2>Log Your Activity</h2>
<form action="LogActivityController" method="post">
    <textarea name="description" placeholder="Describe your activity..." required></textarea><br>
    <input type="submit" value="Save Activity" />
</form>

</body>
</html>