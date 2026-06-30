package com.Firstapp.controller;

import java.io.IOException;

import com.Firstapp.imp.RestaurantDAOImpl;
import com.Firstapp.model.Restaurant;
import com.Firstapp.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/addRestaurant")
public class AddRestaurantServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        User admin = (User) session.getAttribute("user");

        Restaurant restaurant = new Restaurant();

        restaurant.setName(request.getParameter("name"));
        restaurant.setCuisineType(request.getParameter("cuisineType"));
        restaurant.setDeliveryTime(Integer.parseInt(request.getParameter("deliveryTime")));
        restaurant.setAddress(request.getParameter("address"));
        restaurant.setRating(Double.parseDouble(request.getParameter("rating")));
        restaurant.setImageURL(request.getParameter("imageURL"));

        restaurant.setAdminUserId(admin.getUserid());
        restaurant.setActive(true);

        RestaurantDAOImpl dao = new RestaurantDAOImpl();

        dao.addRestaurant(restaurant);

        response.sendRedirect("restaurantManagement");
    }
}