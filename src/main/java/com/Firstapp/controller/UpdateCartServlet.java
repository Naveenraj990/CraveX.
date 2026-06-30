package com.Firstapp.controller;

import java.io.IOException;

import com.Firstapp.cart.Cart;
import com.Firstapp.cart.CartItem;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/updateCart")
public class UpdateCartServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req,
                          HttpServletResponse resp)
                          throws ServletException, IOException {

        HttpSession session = req.getSession();

        Cart cart =
        (Cart)session.getAttribute("cart");

        int menuId =
        Integer.parseInt(
        req.getParameter("menuId"));

        String action =
        req.getParameter("action");

        CartItem item =
        cart.getItems().get(menuId);

        if(item != null){

            if(action.equals("increase")){

                item.setQuantity(
                item.getQuantity()+1);

            }
            else if(action.equals("decrease")){

                int qty =
                item.getQuantity()-1;

                if(qty <= 0){

                    cart.getItems()
                    .remove(menuId);

                }
                else{

                    item.setQuantity(qty);
                }
            }
        }

        session.setAttribute("cart", cart);

        resp.sendRedirect("cart.jsp");
    }
}