package com.Firstapp.service;

import com.Firstapp.DAO.UserDAO;
import com.Firstapp.imp.UserDAOImp;
import com.Firstapp.model.User;

public class UserService {

    private UserDAOImp dao =
            new UserDAOImp();

    public User login(String email,
                      String password) {

        return dao.validateUser(
                email,
                password);
    }
}