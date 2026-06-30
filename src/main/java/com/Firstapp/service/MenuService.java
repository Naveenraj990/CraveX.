package com.Firstapp.service;

import java.util.List;

import com.Firstapp.imp.MenuDAOImpl;
import com.Firstapp.model.Menu;

public class MenuService {

    MenuDAOImpl dao =
            new MenuDAOImpl();

    public List<Menu>
        getRestaurantMenu(
        int restaurantId) {

        return dao
            .getMenusByRestaurant(
            restaurantId);
    }
}
