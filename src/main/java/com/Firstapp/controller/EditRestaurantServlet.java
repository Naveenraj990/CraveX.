package com.Firstapp.controller;

import java.io.IOException;

import com.Firstapp.imp.RestaurantDAOImpl;
import com.Firstapp.model.Restaurant;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/editRestaurant")
public class EditRestaurantServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        int restaurantId =
                Integer.parseInt(request.getParameter("id"));

        RestaurantDAOImpl dao =
                new RestaurantDAOImpl();

        Restaurant restaurant =
                dao.getRestaurant(restaurantId);

        request.setAttribute(
                "restaurant",
                restaurant);

        request.getRequestDispatcher("editRestaurant.jsp")
        .forward(request, response);
    }
}