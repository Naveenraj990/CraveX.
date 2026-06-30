package com.Firstapp.service;

import java.util.Map;

import com.Firstapp.cart.Cart;
import com.Firstapp.cart.CartItem;
import com.Firstapp.model.Menu;

public class CartService {

    private Cart cart;

    public CartService() {
        cart = new Cart();
    }

    // Add item to cart
    public void addItem(Menu menu, int quantity) {

        Map<Integer, CartItem> items =
                cart.getItems();

        if(items.containsKey(menu.getMenuId())) {

            CartItem existing =
                    items.get(menu.getMenuId());

            existing.setQuantity(
                existing.getQuantity() + quantity);

        } else {

            CartItem item = new CartItem(
                    menu.getMenuId(),
                    menu.getItemName(),
                    menu.getPrice(),
                    quantity);
            item.setImageURL(
                    menu.getImageURL());

            items.put(menu.getMenuId(), item);
        }
    }

    // Remove item
    public void removeItem(int menuId) {

        cart.getItems().remove(menuId);
    }

    // Update quantity
    public void updateQuantity(
            int menuId,
            int quantity) {

        CartItem item =
                cart.getItems().get(menuId);

        if(item != null) {
            item.setQuantity(quantity);
        }
    }

    // View cart
    public void displayCart() {

        double total = 0;

        for(CartItem item :
                cart.getItems().values()) {

            System.out.println(
                    item.getItemName()
                    + " x "
                    + item.getQuantity()
                    + " = "
                    + item.getTotalPrice());

            total += item.getTotalPrice();
        }

        System.out.println(
                "Grand Total = " + total);
    }

    // Get total amount
    public double getTotalAmount() {

        double total = 0;

        for(CartItem item :
                cart.getItems().values()) {

            total += item.getTotalPrice();
        }

        return total;
    }

    // Empty cart
    public void clearCart() {
        cart.getItems().clear();
    }

    public Cart getCart() {
        return cart;
    }
    public void setCart(Cart cart) {
        this.cart = cart;
    }
}