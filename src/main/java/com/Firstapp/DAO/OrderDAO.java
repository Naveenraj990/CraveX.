package com.Firstapp.DAO;

import java.util.List;

import com.Firstapp.model.OrderTable;

public interface OrderDAO {

	int addOrder(OrderTable order);

    OrderTable getOrder(int orderId);

    List<OrderTable> getOrdersByUser(int userId);

    void updateOrder(OrderTable order);

    void deleteOrder(int orderId);

	List<OrderTable> getAllOrders();
}
