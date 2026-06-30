package com.Firstapp.controller;

import java.io.IOException;

import com.Firstapp.imp.MenuDAOImpl;
import com.Firstapp.model.Menu;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/editMenu")
public class EditMenuServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        int menuId =
                Integer.parseInt(request.getParameter("id"));

        MenuDAOImpl dao =
                new MenuDAOImpl();

        Menu menu =
                dao.getMenu(menuId);

        request.setAttribute("menu", menu);

        request.getRequestDispatcher("editMenu.jsp")
               .forward(request, response);
    }
}