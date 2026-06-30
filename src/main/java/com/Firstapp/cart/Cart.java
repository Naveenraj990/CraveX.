package com.Firstapp.cart;

import java.util.HashMap;
import java.util.Map;

import com.Firstapp.model.Menu;

public class Cart {

    private Map<Integer, CartItem> items =
            new HashMap<>();

    public Map<Integer, CartItem> getItems() {
        return items;
    }
    public void removeItem(int menuId){

        CartItem item =
        items.get(menuId);

        if(item != null){

            if(item.getQuantity() > 1){

                item.setQuantity(
                item.getQuantity()-1);

            }
            else{

                items.remove(menuId);
            }
        }
    }

    public void addItem(
            Menu menu,
            int quantity) {

        int menuId =
                menu.getMenuId();

        if(items.containsKey(menuId)) {

            CartItem existingItem =
                    items.get(menuId);

            existingItem.setQuantity(
                    existingItem.getQuantity()
                    + quantity);
        }
        else {

        	CartItem item =
        	        new CartItem(
        	                menuId,
        	                menu.getItemName(),
        	                menu.getPrice(),
        	                quantity);

            items.put(
                    menuId,
                    item);
        }
    }
    public void increaseQuantity(int menuId){

        CartItem item = items.get(menuId);

        if(item != null){

            item.setQuantity(
            item.getQuantity() + 1);
        }
    }

    public void decreaseQuantity(int menuId){

        CartItem item = items.get(menuId);

        if(item != null){

            if(item.getQuantity() > 1){

                item.setQuantity(
                item.getQuantity() - 1);
            }
            else{

                items.remove(menuId);
            }
        }
    }
}