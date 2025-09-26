<%@ page contentType="text/html; charset=UTF-8" language="java"%>
<%@ page import="java.util.*, com.al.model.ActivityModel"%>
<%
String currentUser = (String) session.getAttribute("username");
if (currentUser == null) {
	response.sendRedirect("login.jsp");
	return;
}

List<ActivityModel> activities = (List<ActivityModel>) request.getAttribute("activities");
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Activity Dashboard</title>
<style>
body {
	font-family: Arial, sans-serif;
	background: #f2f6fa;
	padding: 40px;
}

h2 {
	text-align: center;
	color: #333;
	margin-bottom: 30px;
}

table {
	width: 90%;
	margin: auto;
	border-collapse: collapse;
	background: #fff;
	box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
}

th, td {
	padding: 12px 18px;
	border-bottom: 1px solid #ddd;
	text-align: left;
}

th {
	background-color: #0078d7;
	color: white;
}

tr:hover {
	background-color: #f1f7ff;
}

.btn {
	padding: 6px 14px;
	background: #0078d7;
	color: white;
	border: none;
	border-radius: 4px;
	text-decoration: none;
	font-size: 13px;
}

.btn:hover {
	background: #005fa3;
}

.nav {
	text-align: center;
	margin-bottom: 20px;
}

.nav a {
	margin: 0 10px;
	text-decoration: none;
	color: #0078d7;
	font-weight: bold;
}

.nav a:hover {
	text-decoration: underline;
}
</style>
</head>
<body>

	<h2>All User Activities</h2>

	<div class="nav">
		<a href="log-activity.jsp">Log New Activity</a> <a href="welcome.jsp">Back
			to Welcome</a> <a href="logout.jsp">Logout</a>
	</div>

	<table>
		<tr>
			<th>User</th>
			<th>Description</th>
			<th>Timestamp</th>
			<th>Action</th>
		</tr>
		<%
		if (activities != null && !activities.isEmpty()) {
			for (ActivityModel act : activities) {
		%>
		<tr>
			<td><%=act.getUsername()%></td>
			<td><%=act.getDescription()%></td>
			<td><%=act.getTimestamp()%></td>
			<td>
				<%
				if (act.getUsername().equals(currentUser)) {
				%> <a href="edit-activity.jsp?id=<%=act.getId()%>" class="btn">Edit</a>
				<a href="DeleteActivityController?id=<%=act.getId()%>" class="btn"
				style="background-color: #d9534f;"
				onclick="return confirm('Are you sure you want to delete this activity?');">
					Delete </a> <%
 } else {
 %> <span style="color: #999;">—</span> <%
 }
 %>
			</td>
		</tr>
		<%
		}
		} else {
		%>
		<tr>
			<td colspan="4" style="text-align: center;">No activity found.</td>
		</tr>
		<%
		}
		%>
	</table>

</body>
</html>