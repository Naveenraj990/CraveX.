package com.Firstapp.controller;

import java.io.IOException;

import com.Firstapp.imp.DashboardDAOImpl;
import com.Firstapp.imp.OrderDAOImpl;
import com.Firstapp.model.Dashboard;
import com.Firstapp.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/adminDashboard")
public class AdminDashboardServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        User user = (User) session.getAttribute("user");

        if (user == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        if(!user.getRole().equalsIgnoreCase("admin")){
            response.sendRedirect("restaurants");
            return;
        }
        OrderDAOImpl orderDao = new OrderDAOImpl();

        request.setAttribute(
                "recentOrders",
                orderDao.getRecentOrders());

        DashboardDAOImpl dao = new DashboardDAOImpl();

        request.setAttribute("totalRestaurants", dao.getTotalRestaurants());
        request.setAttribute("totalUsers", dao.getTotalUsers());
        request.setAttribute("totalOrders", dao.getTotalOrders());
        request.setAttribute("totalRevenue", dao.getTotalRevenue());

        request.setAttribute("dashboard", dao);

        request.getRequestDispatcher("adminDashboard.jsp").forward(request, response);
    }
}