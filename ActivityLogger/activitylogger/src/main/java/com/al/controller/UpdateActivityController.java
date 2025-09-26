package com.al.controller;

import com.al.dao.ActivityDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/UpdateActivityController")
public class UpdateActivityController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("username") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        int id = Integer.parseInt(request.getParameter("id"));
        String updatedDesc = request.getParameter("description");

        ActivityDAO dao = new ActivityDAO();
        dao.updateActivity(id, updatedDesc);

        response.sendRedirect("dashboard"); // Controller that loads updated list
    }
}