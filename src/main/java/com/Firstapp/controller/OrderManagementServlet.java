package com.Firstapp.controller;

import java.io.IOException;
import java.util.List;

import com.Firstapp.imp.OrderDAOImpl;
import com.Firstapp.model.OrderTable;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/orderManagement")
public class OrderManagementServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        OrderDAOImpl dao = new OrderDAOImpl();

        List<OrderTable> orders = dao.getAllOrders();

        System.out.println("Orders Found = " + orders.size());
        request.setAttribute("orders", orders);
        request.getRequestDispatcher("orderManagement.jsp")
               .forward(request, response);
    }
}
