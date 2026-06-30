package com.Firstapp.controller;

import java.io.IOException;

import com.Firstapp.imp.UserDAOImp;
import com.Firstapp.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        System.out.println("Login Attempt : " + email);

        UserDAOImp userDao = new UserDAOImp();

        User user = userDao.validateUser(email, password);

        if (user != null) {

            HttpSession session = request.getSession(true);

            session.setAttribute("user", user);

            System.out.println("Login Success");
            System.out.println("User Id = " + user.getUserid());
            System.out.println("Username = " + user.getUsername());
            System.out.println("Role = " + user.getRole());

            // Redirect based on role
            if ("admin".equalsIgnoreCase(user.getRole())) {

                response.sendRedirect("adminDashboard");

            } else {

                response.sendRedirect("restaurants");

            }

        } else {

            System.out.println("Invalid Email Or Password");

            request.setAttribute("error",
                    "Invalid Email or Password");

            request.getRequestDispatcher("login.jsp")
                   .forward(request, response);
        }
    }
}