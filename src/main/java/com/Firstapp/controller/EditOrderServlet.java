package com.Firstapp.controller;

import java.io.IOException;

import com.Firstapp.imp.OrderDAOImpl;
import com.Firstapp.model.OrderTable;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/editOrder")
public class EditOrderServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        int orderId =
                Integer.parseInt(request.getParameter("id"));

        OrderDAOImpl dao =
                new OrderDAOImpl();

        OrderTable order =
                dao.getOrder(orderId);

        request.setAttribute("order", order);

        request.getRequestDispatcher("editOrder.jsp")
               .forward(request, response);
    }
}