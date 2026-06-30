package com.Firstapp.controller;

import java.io.IOException;
import java.util.List;

import com.Firstapp.imp.UserDAOImp;
import com.Firstapp.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/userManagement")
public class UserManagementServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        UserDAOImp dao = new UserDAOImp();

        List<User> users = dao.getAllUser();

        request.setAttribute("users", users);

        request.getRequestDispatcher("userManagement.jsp")
               .forward(request, response);
    }
}