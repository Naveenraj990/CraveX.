package com.Firstapp.controller;

import java.io.IOException;
import java.util.List;

import com.Firstapp.imp.MenuDAOImpl;
import com.Firstapp.model.Menu;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/menuManagement")
public class MenuManagementServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        MenuDAOImpl dao =
                new MenuDAOImpl();

        List<Menu> menus =
                dao.getAllMenus();

        request.setAttribute("menus", menus);

        request.getRequestDispatcher("menuManagement.jsp")
               .forward(request, response);

    }
}