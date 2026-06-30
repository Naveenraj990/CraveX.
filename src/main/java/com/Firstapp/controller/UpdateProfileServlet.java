package com.Firstapp.controller;

import java.io.IOException;

import com.Firstapp.imp.UserDAOImp;
import com.Firstapp.model.User;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/updateProfile")
public class UpdateProfileServlet
extends HttpServlet {


@Override
protected void doPost(
        HttpServletRequest request,
        HttpServletResponse response)
        throws IOException {

    HttpSession session =
            request.getSession(false);

    if(session == null){

        response.sendRedirect("login.jsp");
        return;
    }

    User user =
    (User)session.getAttribute("user");

    if(user == null){

        System.out.println(
        "User object not found in session");

        response.sendRedirect("login.jsp");
        return;
    }

    user.setUsername(
            request.getParameter(
                    "username"));

    user.setEmail(
            request.getParameter(
                    "email"));

    user.setAddress(
            request.getParameter(
                    "address"));

    UserDAOImp dao =
            new UserDAOImp();

    dao.updateuser(user);

    session.setAttribute(
            "user",
            user);

    response.sendRedirect(
            "account.jsp");
}


}
