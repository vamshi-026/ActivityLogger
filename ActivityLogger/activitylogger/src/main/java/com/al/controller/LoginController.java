package com.al.controller;

import java.io.IOException;

import com.al.dao.RegisterDAO;
import com.al.model.LoginModel;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
@WebServlet("/login")
public class LoginController extends HttpServlet {
	private static final long serialVersionUID = 1L;
    public LoginController() {
        super();
    }
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String username = request.getParameter("username");
		String password = request.getParameter("password");
		LoginModel lm = new LoginModel();
		lm.setUsername(username);
		lm.setPassword(password);
		RegisterDAO rd = new RegisterDAO();
		String status = rd.selectFromUser(lm);
		
		if(status.equals("true")) {
			HttpSession session = request.getSession();
			session.setAttribute("username",username);
			System.out.println("success");
			RequestDispatcher r = request.getRequestDispatcher("welcome.jsp");
			r.forward(request, response);
		}
		else {
			System.out.println("something went wrong");
			RequestDispatcher r = request.getRequestDispatcher("login.jsp");
			r.forward(request, response);
		}
		
	}
}
