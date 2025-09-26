package com.al.controller;

import com.al.dao.RegisterDAO;
import com.al.model.RegisterModel;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/registercontroller")
public class RegisterController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public RegisterController() {
        super();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 1. Get form data
        String username = request.getParameter("username");
        String firstname = request.getParameter("firstname");
        String lastname = request.getParameter("lastname");
        String password = request.getParameter("password");
        String email = request.getParameter("email");
        String fullname = request.getParameter("fullname");
        int age = Integer.parseInt(request.getParameter("age"));
        long phonenumber = Long.parseLong(request.getParameter("phonenumber"));

        // 2. Populate model
        RegisterModel rm = new RegisterModel();
        rm.setUsername(username);
        rm.setFirstname(firstname);
        rm.setLastname(lastname);
        rm.setPassword(password);
        rm.setEmail(email);
        rm.setFullname(fullname);
        rm.setAge(age);
        rm.setPhonenumber(phonenumber);

        // 3. Call DAO
        RegisterDAO dao = new RegisterDAO();
        String result = dao.insertIntoUser(rm);

        // 4. Navigate based on outcome
        if (result.equals("true")) {
            response.sendRedirect("registersuccess.jsp");
        } else {
            response.sendRedirect("registerfailed.jsp");
        }
    }
}