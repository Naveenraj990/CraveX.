package com.Firstapp.controller;

import java.io.IOException;

import com.Firstapp.imp.UserDAOImp;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/deleteUser")
public class DeleteUserServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        int userId =
                Integer.parseInt(request.getParameter("id"));

        UserDAOImp dao =
                new UserDAOImp();

        dao.deleteUser(userId);

        response.sendRedirect("userManagement");
    }
}