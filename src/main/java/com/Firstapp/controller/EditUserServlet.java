package com.Firstapp.controller;

import java.io.IOException;

import com.Firstapp.imp.UserDAOImp;
import com.Firstapp.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/editUser")
public class EditUserServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        int userId =
                Integer.parseInt(request.getParameter("id"));

        UserDAOImp dao = new UserDAOImp();

        User user = dao.getUser(userId);

        request.setAttribute("user", user);

        request.getRequestDispatcher("editUser.jsp")
               .forward(request, response);
    }
}