<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Activity Logger - Home</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f2f6fa;
            display: flex;
            flex-direction: column;
            align-items: center;
            justify-content: center;
            height: 100vh;
        }
        h1 {
            margin-bottom: 40px;
            color: #333;
        }
        .btn-group {
            display: flex;
            gap: 30px;
        }
        .btn {
            padding: 12px 24px;
            font-size: 16px;
            background-color: #0078d7;
            border: none;
            color: white;
            border-radius: 5px;
            cursor: pointer;
            text-decoration: none;
        }
        .btn:hover {
            background-color: #005fa3;
        }
    </style>
</head>
<body>

    <h1>Welcome to Activity Logger</h1>
    <div class="btn-group">
        <a href="login.jsp" class="btn">Login</a>
        <a href="register.jsp" class="btn">Register</a>
    </div>

</body>
</html>