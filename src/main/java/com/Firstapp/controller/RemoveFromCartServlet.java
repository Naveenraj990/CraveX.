package com.Firstapp.controller;

import java.io.IOException;

import com.Firstapp.cart.Cart;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/removeFromCart")
public class RemoveFromCartServlet
extends HttpServlet {

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session =
                request.getSession();

        Cart cart =
                (Cart) session.getAttribute("cart");

        if(cart != null) {

            int menuId =
                    Integer.parseInt(
                    request.getParameter(
                    "menuId"));

            cart.removeItem(menuId);
        }

        response.sendRedirect("cart.jsp");
    }
}