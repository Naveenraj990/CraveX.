package com.Firstapp.DAO;

import java.util.List;

import com.Firstapp.model.OrderItem;

public interface OrderItemDAO {

	  void addOrderItem(OrderItem item);

	    OrderItem getOrderItem(int orderItemId);

	    List<OrderItem> getItemsByOrder(int orderId);

	    void updateOrderItem(OrderItem item);

	    void deleteOrderItem(int orderItemId);
}
