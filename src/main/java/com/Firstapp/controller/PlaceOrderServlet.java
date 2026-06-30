package com.Firstapp.controller;

import java.io.IOException;

import com.Firstapp.cart.Cart;
import com.Firstapp.service.CartService;
import com.Firstapp.service.OrderService;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/placeOrder")
public class PlaceOrderServlet extends HttpServlet {

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws IOException {

        HttpSession session =
                request.getSession();

        Cart cart =
                (Cart) session.getAttribute(
                        "cart");

        if(cart == null ||
           cart.getItems().isEmpty()) {

            response.sendRedirect(
                    "cart.jsp");

            return;
        }

        CartService cartService =
                new CartService();

        cartService.setCart(cart);

        OrderService orderService =
                new OrderService(
                        cartService);

        com.Firstapp.model.User user =
        		(com.Firstapp.model.User)
        		session.getAttribute("user");

        		if(user == null){

        		    response.sendRedirect("login.jsp");
        		    return;
        		}
        		
        		String paymentMethod =
        				request.getParameter("payment");

        				orderService.placeOrder(
        				        user.getUserid(),
        				        1,
        				        paymentMethod);

        session.removeAttribute(
                "cart");

        response.sendRedirect(
                "orderSuccess.jsp");
    }
}