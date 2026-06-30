package com.Firstapp.imp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.Firstapp.DAO.OrderItemDAO;
import com.Firstapp.model.OrderItem;
import com.Firstapp.utility.DBConnection;

public class OrderItemDAOImpl implements OrderItemDAO {

    Connection con;

    public OrderItemDAOImpl() {
        con = DBConnection.getConnection();
    }

    @Override
    public void addOrderItem(OrderItem item) {

        String sql = "INSERT INTO orderitem(OrderId, MenuId, Quantity, ItemTotal) VALUES(?,?,?,?)";

        try {
            PreparedStatement pstmt = con.prepareStatement(sql);

            pstmt.setInt(1, item.getOrderId());
            pstmt.setInt(2, item.getMenuId());
            pstmt.setInt(3, item.getQuantity());
            pstmt.setDouble(4, item.getItemTotal());

            pstmt.executeUpdate();

            System.out.println("Order Item Added Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public OrderItem getOrderItem(int orderItemId) {

       OrderItem item = null;

        String sql = "SELECT * FROM orderitem WHERE OrderItemId=?";

        try {
            PreparedStatement pstmt = con.prepareStatement(sql);

            pstmt.setInt(1, orderItemId);

            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {

                item = new OrderItem();

                item.setOrderItemId(rs.getInt("OrderItemId"));
                item.setOrderId(rs.getInt("OrderId"));
                item.setMenuId(rs.getInt("MenuId"));
                item.setQuantity(rs.getInt("Quantity"));
                item.setItemTotal(rs.getDouble("ItemTotal"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return item;
    }

    @Override
    public List<OrderItem> getItemsByOrder(int orderId) {

        List<OrderItem> items = new ArrayList<>();

        String sql = "SELECT * FROM orderitem WHERE OrderId=?";

        try {
            PreparedStatement pstmt = con.prepareStatement(sql);

            pstmt.setInt(1, orderId);

            ResultSet rs = pstmt.executeQuery();

            while(rs.next()) {

                OrderItem item = new OrderItem();

                item.setOrderItemId(rs.getInt("OrderItemId"));
                item.setOrderId(rs.getInt("OrderId"));
                item.setMenuId(rs.getInt("MenuId"));
                item.setQuantity(rs.getInt("Quantity"));
                item.setItemTotal(rs.getDouble("ItemTotal"));

                items.add(item);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return items;
    }
    
    
    @Override
    public void updateOrderItem(OrderItem item) {

        String sql = "UPDATE orderitem SET OrderId=?, MenuId=?, Quantity=?, ItemTotal=? WHERE OrderItemId=?";

        try {
            PreparedStatement pstmt = con.prepareStatement(sql);

            pstmt.setInt(1, item.getOrderId());
            pstmt.setInt(2, item.getMenuId());
            pstmt.setInt(3, item.getQuantity());
            pstmt.setDouble(4, item.getItemTotal());
            pstmt.setInt(5, item.getOrderItemId());

            pstmt.executeUpdate();

            System.out.println("Order Item Updated Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteOrderItem(int orderItemId) {

        String sql = "DELETE FROM orderitem WHERE OrderItemId=?";

        try {
            PreparedStatement pstmt = con.prepareStatement(sql);

            pstmt.setInt(1, orderItemId);

            pstmt.executeUpdate();

            System.out.println("Order Item Deleted Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}