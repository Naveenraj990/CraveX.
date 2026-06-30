package com.Firstapp.controller;

import java.io.IOException;

import com.Firstapp.imp.UserDAOImp;
import com.Firstapp.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/updateUser")
public class UpdateUserServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        User user = new User();

        user.setUserid(
                Integer.parseInt(request.getParameter("userId")));

        user.setUsername(
                request.getParameter("username"));

        user.setEmail(
                request.getParameter("email"));

        user.setAddress(
                request.getParameter("address"));

        user.setRole(
                request.getParameter("role"));

        UserDAOImp dao = new UserDAOImp();

        dao.updateuser(user);

        response.sendRedirect("userManagement");
    }
}