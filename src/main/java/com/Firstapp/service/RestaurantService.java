package com.Firstapp.service;

import java.util.List;

import com.Firstapp.imp.RestaurantDAOImpl;
import com.Firstapp.model.Restaurant;

public class RestaurantService {

    RestaurantDAOImpl dao =
            new RestaurantDAOImpl();

    public List<Restaurant>
            getAllRestaurants() {

        return dao.getAllRestaurants();
    }
}
