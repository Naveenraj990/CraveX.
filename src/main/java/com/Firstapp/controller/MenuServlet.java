package com.Firstapp.controller;

import java.io.IOException;
import java.util.List;

import com.Firstapp.imp.MenuDAOImpl;
import com.Firstapp.model.Menu;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/menu")
public class MenuServlet extends HttpServlet {

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        int restaurantId =
                Integer.parseInt(
                        request.getParameter(
                                "restaurantId"));

        MenuDAOImpl menuDao =
                new MenuDAOImpl();

        List<Menu> menuList = menuDao.getMenusByRestaurant( restaurantId);

        request.setAttribute(
                "menuList",
                menuList);

        RequestDispatcher rd =
                request.getRequestDispatcher(
                        "menu.jsp");

        rd.forward(
                request,
                response);
    }
}