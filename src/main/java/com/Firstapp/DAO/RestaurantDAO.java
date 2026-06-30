package com.Firstapp.DAO;

import java.util.List;

import com.Firstapp.model.Restaurant;

public interface RestaurantDAO {

	void addRestaurant(Restaurant restaurant);

    Restaurant getRestaurant(int restaurantId);

    List<Restaurant> getAllRestaurants();

    void updateRestaurant(Restaurant restaurant);

    void deleteRestaurant(int restaurantId);

	List<Restaurant> searchRestaurant(String keyword);

	String getRestaurantName(int restaurantId);
}
