package com.Firstapp.controller;

import java.io.IOException;

import com.Firstapp.imp.OrderDAOImpl;
import com.Firstapp.imp.RestaurantDAOImpl;
import com.Firstapp.imp.UserDAOImp;
import com.Firstapp.imp.MenuDAOImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/reportManagement")
public class ReportServlet extends HttpServlet{

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        RestaurantDAOImpl restaurantDAO =
                new RestaurantDAOImpl();

        UserDAOImp userDAO =
                new UserDAOImp();

        OrderDAOImpl orderDAO =
                new OrderDAOImpl();
        
        MenuDAOImpl menuDAO=new MenuDAOImpl();
        request.setAttribute(
                "totalRestaurants",
                restaurantDAO.getAllRestaurants().size());

        request.setAttribute(
                "totalUsers",
                userDAO.getAllUser().size());

        request.setAttribute(
                "totalOrders",
                orderDAO.getAllOrders().size());

        request.setAttribute(
                "totalRevenue",
                orderDAO.getTotalRevenue());

        double revenue = 0;

        for(var order : orderDAO.getAllOrders()){

            revenue += order.getTotalAmount();

        }

        request.setAttribute("revenue", orderDAO.getTotalRevenue());
        request.setAttribute(
        		"statusReport",
        		orderDAO.getOrderStatusReport());

        		request.setAttribute(
        		"paymentReport",
        		orderDAO.getPaymentReport());

        		request.setAttribute(
        		"topItems",
        		menuDAO.getTopSellingItems());

        request.getRequestDispatcher("reportManagement.jsp")
                .forward(request, response);
    }
}