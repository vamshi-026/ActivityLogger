package com.al.controller;

import java.io.IOException;
import java.util.List;

import com.al.dao.ActivityDAO;
import com.al.model.ActivityModel;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
@WebServlet("/dashboard")
public class DashboardController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("username") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        ActivityDAO dao = new ActivityDAO();
        List<ActivityModel> activities = dao.getAllActivities();

        request.setAttribute("activities", activities);
        request.getRequestDispatcher("dashboard.jsp").forward(request, response);
    }
}
