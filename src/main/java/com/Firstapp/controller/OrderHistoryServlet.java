package com.Firstapp.controller;

import java.io.IOException;
import java.util.List;

import com.Firstapp.imp.OrderDAOImpl;
import com.Firstapp.model.OrderTable;
import com.Firstapp.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/orderHistory")
public class OrderHistoryServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        User user = (User) session.getAttribute("user");

        if(user == null){

            response.sendRedirect("login.jsp");
            return;

        }

        System.out.println("Logged User Id = " + user.getUserid());

        OrderDAOImpl dao = new OrderDAOImpl();

        List<OrderTable> orders =
                dao.getOrdersByUser(user.getUserid());

        System.out.println("Orders Found = " + orders.size());

        for(OrderTable order : orders){

            System.out.println(
                    "Order ID = " + order.getOrderId()
                    + " User ID = " + order.getUserId());

        }

        request.setAttribute("orders", orders);

        request.getRequestDispatcher("orderHistory.jsp")
                .forward(request, response);
    }
}