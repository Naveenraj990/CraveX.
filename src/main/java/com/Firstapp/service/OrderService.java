package com.Firstapp.service;

import java.util.List;

import com.Firstapp.cart.CartItem;
import com.Firstapp.imp.OrderDAOImpl;
import com.Firstapp.imp.OrderItemDAOImpl;
import com.Firstapp.model.OrderItem;
import com.Firstapp.model.OrderTable;

public class OrderService {

    private CartService cartService;

    private OrderDAOImpl orderDao;
    private OrderItemDAOImpl orderItemDao;

    public OrderService(CartService cartService) {

        this.cartService = cartService;

        orderDao = new OrderDAOImpl();
        orderItemDao = new OrderItemDAOImpl();
    }

    public void placeOrder(int userId,
                           int restaurantId,
                           String paymentMethod) {

        double totalAmount =
                cartService.getTotalAmount();

        // Create Order

        OrderTable order =
                new OrderTable();

        order.setUserId(userId);
        order.setRestaurantId(restaurantId);
        order.setOrderDate(
                java.time.LocalDateTime.now()
                .toString());

        order.setTotalAmount(totalAmount);
        order.setStatus("pending");

        System.out.println("Payment Method = " + paymentMethod);

        switch(paymentMethod.toUpperCase()){

            case "COD":
                order.setPaymentMethod("pending");
                break;

            case "UPI":
            case "CARD":
            case "DEBIT":
                order.setPaymentMethod("paid");
                break;

            default:
                order.setPaymentMethod("pending");
                break;
        }

        int orderId = orderDao.addOrder(order);

        System.out.println(
                "Order Added Successfully");

        // Create Order Items

        for(CartItem item :
                cartService.getCart()
                .getItems()
                .values()) {

            OrderItem orderItem =
                    new OrderItem();

            orderItem.setOrderId(orderId);

            orderItem.setMenuId(
                    item.getMenuId());

            orderItem.setQuantity(
                    item.getQuantity());

            orderItem.setItemTotal(
                    item.getTotalPrice());

            orderItemDao.addOrderItem(
                    orderItem);
        }

        System.out.println(
                "Order Items Added");

        cartService.clearCart();

        System.out.println(
                "Cart Cleared");
        
        
        
    }
    public void displayOrderHistory(int userId) {

        List<OrderTable> orders =
                orderDao.getOrdersByUser(userId);

        if(orders.isEmpty()) {

            System.out.println("No Orders Found");
            return;
        }

        System.out.println("\n===== ORDER HISTORY =====");

        for(OrderTable order : orders) {

            System.out.println(
                    "Order ID : "
                    + order.getOrderId());

            System.out.println(
                    "Restaurant ID : "
                    + order.getRestaurantId());

            System.out.println(
                    "Amount : "
                    + order.getTotalAmount());

            System.out.println(
                    "Status : "
                    + order.getStatus());

            System.out.println(
                    "Date : "
                    + order.getOrderDate());

            System.out.println(
                    "---------------------");
        }
    }
}