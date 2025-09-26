package com.al.controller;
import java.io.IOException;

import com.al.dao.ActivityDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/DeleteActivityController")
public class DeleteActivityController extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        String currentUser = (session != null) ? (String) session.getAttribute("username") : null;

        if (currentUser == null) {
            response.sendRedirect("login.jsp");
            return;
        } 	

        int id = Integer.parseInt(request.getParameter("id"));
        ActivityDAO dao = new ActivityDAO();
        dao.deleteActivity(id);
        response.sendRedirect("dashboard");
    }
}
