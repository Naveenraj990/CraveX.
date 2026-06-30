package com.Firstapp.controller;

import java.io.IOException;

import com.Firstapp.cart.Cart;
import com.Firstapp.model.Menu;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/addToCart")
public class AddToCartServlet extends HttpServlet {

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws IOException {

        int menuId =
                Integer.parseInt(
                        request.getParameter(
                                "menuId"));

        String itemName =
                request.getParameter(
                        "itemName");

        double price =
                Double.parseDouble(
                        request.getParameter(
                                "price"));

        int quantity =
                Integer.parseInt(
                        request.getParameter(
                                "quantity"));
        String imageURL =
        		request.getParameter("imageURL");

        HttpSession session =
                request.getSession();

        Cart cart = (Cart) session.getAttribute("cart");

        if(cart == null) {

            cart = new Cart();

            session.setAttribute(
                    "cart",
                    cart);
        }

        Menu menu = new Menu();

        menu.setMenuId(menuId);
        menu.setItemName(itemName);
        menu.setPrice(price);
        menu.setImageURL(imageURL);

        cart.addItem(menu, quantity);

        response.sendRedirect(
                "cart.jsp");
    }
}