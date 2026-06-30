package com.Firstapp.controller;

import java.io.IOException;

import com.Firstapp.imp.OrderDAOImpl;
import com.Firstapp.model.OrderTable;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/updateOrder")
public class UpdateOrderServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        int orderId =
                Integer.parseInt(request.getParameter("orderId"));

        String status =
                request.getParameter("status");

        OrderDAOImpl dao =
                new OrderDAOImpl();

        OrderTable order =
                dao.getOrder(orderId);

        order.setStatus(status);
        
        System.out.println("Order ID = " + order.getOrderId());
        System.out.println("New Status = " + order.getStatus());

        dao.updateOrder(order);

        response.sendRedirect("orderManagement");
    }
}