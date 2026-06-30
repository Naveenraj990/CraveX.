package com.Firstapp.controller;

import java.io.IOException;
import java.util.List;

import com.Firstapp.imp.RestaurantDAOImpl;
import com.Firstapp.model.Restaurant;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/restaurants")
public class RestaurantServlet extends HttpServlet {

	
    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {
    	System.out.println(
    	        "HELLO FROM RESTAURANT SERVLET");
    	System.out.println("RESTAURANT SERVLET EXECUTED");
        RestaurantDAOImpl restaurantDao =
                new RestaurantDAOImpl();

        List<Restaurant> restaurants =
                restaurantDao.getAllRestaurants();
        System.out.println("Restaurant Count = "
                + restaurants.size());

        for(Restaurant r : restaurants) {

            System.out.println(
                    r.getRestaurantId() + " "
                  + r.getName());
        }

        request.setAttribute(
                "restaurants",
                restaurants);

        RequestDispatcher rd =
                request.getRequestDispatcher(
                        "restaurants.jsp");

        rd.forward(
                request,
                response);
    }
}