package com.Firstapp.controller;

import java.io.IOException;
import java.util.List;

import com.Firstapp.imp.RestaurantDAOImpl;
import com.Firstapp.model.Restaurant;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/searchRestaurant")
public class SearchRestaurantServlet extends HttpServlet{
	
	  private static final long serialVersionUID = 1L;
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException{

        String keyword =
                request.getParameter("keyword");

        RestaurantDAOImpl dao =
                new RestaurantDAOImpl();

        List<Restaurant> restaurants =
                dao.searchRestaurant(keyword);

        request.setAttribute(
                "restaurants",
                restaurants);

        request.getRequestDispatcher(
                "restaurants.jsp")
                .forward(request,response);
    }
}
