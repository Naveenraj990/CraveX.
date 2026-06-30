package com.Firstapp.imp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import com.Firstapp.DAO.OrderDAO;
import com.Firstapp.model.OrderTable;
import com.Firstapp.utility.DBConnection;

public class OrderDAOImpl implements OrderDAO {

	 Connection con;

    public OrderDAOImpl() {
        con = DBConnection.getConnection();
    }

    @Override
    public int addOrder(OrderTable order) {

        int generatedOrderId = 0;

        String sql =
        "INSERT INTO ordertable(UserId,RestaurantId,OrderDate,TotalAmount,Status,paymentsts) VALUES(?,?,?,?,?,?)";

        try {

            PreparedStatement pstmt =
            con.prepareStatement(
            sql,
            Statement.RETURN_GENERATED_KEYS);

            pstmt.setInt(1, order.getUserId());
            pstmt.setInt(2, order.getRestaurantId());
            pstmt.setString(3, order.getOrderDate());
            pstmt.setDouble(4, order.getTotalAmount());
            pstmt.setString(5, order.getStatus());
            pstmt.setString(6, order.getPaymentMethod());

            System.out.println("UserId = " + order.getUserId());
            System.out.println("RestaurantId = " + order.getRestaurantId());
            System.out.println("Amount = " + order.getTotalAmount());
            System.out.println("Status = " + order.getStatus());
            System.out.println("Payment = " + order.getPaymentMethod());
            int rows = pstmt.executeUpdate();

            System.out.println("Rows Inserted = " + rows);

            ResultSet rs = pstmt.getGeneratedKeys();

            if(rs.next()) {

                generatedOrderId = rs.getInt(1);
            }

            System.out.println(
                    "Generated Order ID = "
                    + generatedOrderId);

            

        } catch(Exception e) {

            e.printStackTrace();
        }

        return generatedOrderId;
    }

    @Override
    public OrderTable getOrder(int orderId) {

        OrderTable order = null;

        String sql = "SELECT * FROM ordertable WHERE OrderId=?";

        try {
            PreparedStatement pstmt = con.prepareStatement(sql);

            pstmt.setInt(1, orderId);

            ResultSet rs = pstmt.executeQuery();

            if(rs.next()) {

                order = new OrderTable();

                order.setOrderId(rs.getInt("OrderId"));
                order.setUserId(rs.getInt("UserId"));
                order.setRestaurantId(rs.getInt("RestaurantId"));
                order.setOrderDate(rs.getString("OrderDate"));
                order.setTotalAmount(rs.getDouble("TotalAmount"));
                order.setStatus(rs.getString("Status"));
                order.setPaymentMethod(rs.getString("Paymentsts"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return order;
    }

    @Override
    public List<OrderTable> getOrdersByUser(int userId) {

        List<OrderTable> orderList = new ArrayList<>();

        String sql =
        		"SELECT o.*, r.Name AS RestaurantName " +
        		"FROM ordertable o " +
        		"JOIN restaurant r ON o.RestaurantId = r.RestaurantId " +
        		"WHERE o.UserId=? " +
        		"ORDER BY o.OrderId DESC";
        try {
            PreparedStatement pstmt = con.prepareStatement(sql);

            pstmt.setInt(1, userId);

            ResultSet rs = pstmt.executeQuery();

            while(rs.next()) {

                OrderTable order = new OrderTable();

                order.setOrderId(rs.getInt("OrderId"));
                order.setUserId(rs.getInt("UserId"));
                order.setRestaurantId(rs.getInt("RestaurantId"));
                order.setOrderDate(rs.getString("OrderDate"));
                order.setTotalAmount(rs.getDouble("TotalAmount"));
                order.setStatus(rs.getString("Status"));
                String payment = rs.getString("Paymentsts");
                order.setRestaurantName(rs.getString("RestaurantName"));

                if(payment == null){
                    payment = "pending";
                }

                order.setPaymentMethod(payment);

                System.out.println("Payment from DB = " + rs.getString("Paymentsts"));
                System.out.println("Payment in Object = " + order.getPaymentMethod());
                
                
                orderList.add(order);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return orderList;
    }
    @Override
    public void updateOrder(OrderTable order) {

        String sql = "UPDATE ordertable SET Status=? WHERE OrderId=?";

        try {

            PreparedStatement pstmt = con.prepareStatement(sql);

            pstmt.setString(1, order.getStatus());
            pstmt.setInt(2, order.getOrderId());

            System.out.println(sql);
            System.out.println("Status = " + order.getStatus());
            System.out.println("OrderId = " + order.getOrderId());

            int rows = pstmt.executeUpdate();

            System.out.println("Rows Updated = " + rows);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @Override
    public void deleteOrder(int orderId) {

        String sql = "DELETE FROM ordertable WHERE OrderId=?";

        try {
            PreparedStatement pstmt = con.prepareStatement(sql);

            pstmt.setInt(1, orderId);

            pstmt.executeUpdate();

            System.out.println("Order Deleted Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public List<OrderTable> getRecentOrders() {

        List<OrderTable> orders = new ArrayList<>();

        String sql =
                "SELECT o.OrderId, " +
                "u.username AS Username, " +
                "r.Name AS RestaurantName, " +
                "o.TotalAmount, " +
                "o.Status, " +
                "o.OrderDate " +
                "FROM ordertable o " +
                "JOIN user u ON o.UserId = u.UserId " +
                "JOIN restaurant r ON o.RestaurantId = r.RestaurantId " +
                "ORDER BY o.OrderId DESC LIMIT 5";

        try {

            PreparedStatement pstmt =
                    con.prepareStatement(sql);

            ResultSet rs =
                    pstmt.executeQuery();

            while(rs.next()) {

                OrderTable order =
                        new OrderTable();

                order.setOrderId(rs.getInt("OrderId"));
                order.setUsername(rs.getString("Username"));
                order.setRestaurantName(rs.getString("RestaurantName"));
                order.setTotalAmount(rs.getDouble("TotalAmount"));
                order.setStatus(rs.getString("Status"));
                order.setOrderDate(rs.getString("OrderDate"));

                orders.add(order);

            }

        } catch(Exception e) {

            e.printStackTrace();

        }

        return orders;
    }
    @Override
    public List<OrderTable> getAllOrders() {

        List<OrderTable> orders = new ArrayList<>();

        String sql =
        		"SELECT o.OrderId, " +
        		"u.Username, " +
        		"r.Name AS RestaurantName, " +
        		"o.TotalAmount, " +
        		"o.Status, " +
        		"o.Paymentsts, " +
        		"o.OrderDate " +
        		"FROM ordertable o " +
        		"JOIN user u ON o.UserId=u.UserId " +
        		"JOIN restaurant r ON o.RestaurantId=r.RestaurantId " +
        		"ORDER BY o.OrderId DESC";
        try {

            PreparedStatement pstmt = con.prepareStatement(sql);

            ResultSet rs = pstmt.executeQuery();

            while(rs.next()) {

                OrderTable order = new OrderTable();

                order.setOrderId(rs.getInt("OrderId"));
                order.setUsername(rs.getString("Username"));
                order.setRestaurantName(rs.getString("RestaurantName"));
                order.setTotalAmount(rs.getDouble("TotalAmount"));
                order.setStatus(rs.getString("Status"));
                order.setPaymentMethod(rs.getString("Paymentsts"));
                order.setOrderDate(rs.getString("OrderDate"));

                orders.add(order);
            }

        } catch(Exception e) {

            e.printStackTrace();

        }

        return orders;
    }
    public double getTotalRevenue(){

        double revenue = 0;

        String sql = "SELECT SUM(TotalAmount) FROM ordertable";

        try{

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            if(rs.next()){

                revenue = rs.getDouble(1);

            }

        }catch(Exception e){

            e.printStackTrace();

        }

        return revenue;
    }
    public HashMap<String,Integer> getOrderStatusReport(){

        HashMap<String,Integer> map = new HashMap<>();

        String sql="SELECT Status,COUNT(*) total FROM ordertable GROUP BY Status";

        try{

            PreparedStatement ps=con.prepareStatement(sql);

            ResultSet rs=ps.executeQuery();

            while(rs.next()){

                map.put(rs.getString("Status"),rs.getInt("total"));

            }

        }catch(Exception e){
            e.printStackTrace();
        }

        return map;
    }
    
    public HashMap<String,Double> getPaymentReport(){

        HashMap<String,Double> map=new HashMap<>();

        String sql="SELECT Paymentsts,SUM(TotalAmount) total FROM ordertable GROUP BY Paymentsts";

        try{

            PreparedStatement ps=con.prepareStatement(sql);

            ResultSet rs=ps.executeQuery();

            while(rs.next()){

                map.put(rs.getString("Paymentsts"),rs.getDouble("total"));

            }

        }catch(Exception e){
            e.printStackTrace();
        }

        return map;
    }
}