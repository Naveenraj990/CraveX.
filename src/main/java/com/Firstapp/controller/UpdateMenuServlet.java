package com.Firstapp.controller;

import java.io.IOException;

import com.Firstapp.imp.MenuDAOImpl;
import com.Firstapp.model.Menu;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/updateMenu")
public class UpdateMenuServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        Menu menu = new Menu();

        menu.setMenuId(
                Integer.parseInt(request.getParameter("menuId")));

        menu.setRestaurantId(
                Integer.parseInt(request.getParameter("restaurantId")));

        menu.setItemName(
                request.getParameter("itemName"));

        menu.setDescription(
                request.getParameter("description"));

        menu.setPrice(
                Double.parseDouble(request.getParameter("price")));

        menu.setCategory(
                request.getParameter("category"));

        menu.setImageURL(
                request.getParameter("imageURL"));

        menu.setAvailable(
                request.getParameter("available") != null);

        MenuDAOImpl dao = new MenuDAOImpl();

        dao.updateMenu(menu);

        response.sendRedirect("menuManagement");
    }
}