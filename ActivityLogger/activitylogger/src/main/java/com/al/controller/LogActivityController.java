package com.al.controller;

import com.al.dao.ActivityDAO;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.ServletException;
import java.io.IOException;

@WebServlet("/LogActivityController")
public class LogActivityController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("username") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        String username = (String) session.getAttribute("username");
        String description = request.getParameter("description");

        ActivityDAO dao = new ActivityDAO();
        dao.logActivity(username, description);

        response.sendRedirect("dashboard"); // Redirect wherever you like after logging
        System.out.println("LogActivityController triggered for user: " + username);
    }
}