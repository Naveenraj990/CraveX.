package com.Firstapp.DAO;

import java.util.List;

import com.Firstapp.model.Menu;

public interface MenuDAO {
	
	
	public void addMenu(Menu menu);

    Menu getMenu(int menuId);

    List<Menu> getMenusByRestaurant(int restaurantId);
    
    List<Menu> getAllMenus();

    void updateMenu(Menu menu);

    void deleteMenu(int menuId);

}
