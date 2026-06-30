package com.Firstapp.controller;

import java.io.IOException;

import com.Firstapp.imp.RestaurantDAOImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/deleteRestaurant")
public class DeleteRestaurantServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        int restaurantId =
                Integer.parseInt(request.getParameter("id"));

        RestaurantDAOImpl dao =
                new RestaurantDAOImpl();

        dao.deleteRestaurant(restaurantId);

        response.sendRedirect("restaurantManagement");
    }
}