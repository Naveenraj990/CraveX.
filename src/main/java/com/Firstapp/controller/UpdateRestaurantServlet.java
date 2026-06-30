package com.Firstapp.controller;

import java.io.IOException;

import com.Firstapp.imp.RestaurantDAOImpl;
import com.Firstapp.model.Restaurant;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/updateRestaurant")
public class UpdateRestaurantServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        Restaurant restaurant = new Restaurant();

        restaurant.setRestaurantId(
                Integer.parseInt(request.getParameter("restaurantId")));

        restaurant.setName(request.getParameter("name"));

        restaurant.setCuisineType(request.getParameter("cuisineType"));

        restaurant.setDeliveryTime(
                Integer.parseInt(request.getParameter("deliveryTime")));

        restaurant.setAddress(request.getParameter("address"));

        restaurant.setRating(
                Double.parseDouble(request.getParameter("rating")));

        restaurant.setImageURL(request.getParameter("imageURL"));

        // Keep these values (or load them from DB if needed)
        restaurant.setAdminUserId(1);
        restaurant.setActive(true);

        RestaurantDAOImpl dao = new RestaurantDAOImpl();

        dao.updateRestaurant(restaurant);

        response.sendRedirect("restaurantManagement");
    }
}