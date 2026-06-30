package com.Firstapp.imp;

import java.sql.*;
import java.util.*;
import com.Firstapp.DAO.RestaurantDAO;
import com.Firstapp.model.Restaurant;
import com.Firstapp.utility.DBConnection;

public class RestaurantDAOImpl implements RestaurantDAO {

    Connection con;

    public RestaurantDAOImpl() {
        con = DBConnection.getConnection();
    }

    @Override
    public void addRestaurant(Restaurant r) {

    	String sql =
    			"INSERT INTO restaurant(Name,CuisineType,DeliveryTime,Address,AdminUserId,Rating,IsActive,ImageURL) VALUES(?,?,?,?,?,?,?,?)";

        try {
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, r.getName());
            ps.setString(2, r.getCuisineType());
            ps.setInt(3, r.getDeliveryTime());
            ps.setString(4, r.getAddress());
            ps.setInt(5, r.getAdminUserId());
            ps.setDouble(6, r.getRating());
            ps.setBoolean(7, r.isActive());
            ps.setString(8, r.getImageURL());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public Restaurant getRestaurant(int restaurantId) {

        Restaurant restaurant = null;

        String sql = "SELECT * FROM restaurant WHERE RestaurantId=?";

        try {
            PreparedStatement pstmt = con.prepareStatement(sql);

            pstmt.setInt(1, restaurantId);

            ResultSet rs = pstmt.executeQuery();

            if(rs.next()) {

                restaurant = new Restaurant();

                restaurant.setRestaurantId(rs.getInt("RestaurantId"));
                restaurant.setName(rs.getString("Name"));
                restaurant.setCuisineType(rs.getString("CuisineType"));
                restaurant.setDeliveryTime(rs.getInt("DeliveryTime"));
                restaurant.setAddress(rs.getString("Address"));
                restaurant.setAdminUserId(rs.getInt("AdminUserId"));
                restaurant.setRating(rs.getDouble("Rating"));
                restaurant.setActive(rs.getBoolean("IsActive"));
                restaurant.setImageURL(rs.getString("ImageURL"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return restaurant;
    }
    @Override
    public List<Restaurant> getAllRestaurants() {

        List<Restaurant> restaurantList = new ArrayList<>();

        String sql = "SELECT * FROM restaurant";

        try {
            PreparedStatement pstmt = con.prepareStatement(sql);
            System.out.println(
                    "Executing Query : "
                    + sql);

            ResultSet rs = pstmt.executeQuery();

            while(rs.next()) {
            	
            	System.out.println(
            	        rs.getInt("RestaurantId")
            	        + " "
            	        + rs.getString("Name"));

                Restaurant restaurant = new Restaurant();

                restaurant.setRestaurantId(rs.getInt("RestaurantId"));
                restaurant.setName(rs.getString("Name"));
                restaurant.setCuisineType(rs.getString("CuisineType"));
                restaurant.setDeliveryTime(rs.getInt("DeliveryTime"));
                restaurant.setAddress(rs.getString("Address"));
                restaurant.setAdminUserId(rs.getInt("AdminUserId"));
                restaurant.setRating(rs.getDouble("Rating"));
                restaurant.setActive(rs.getBoolean("IsActive"));
                restaurant.setImageURL(rs.getString("ImageURL"));

                restaurantList.add(restaurant);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return restaurantList;
    }

    @Override
    public void updateRestaurant(Restaurant restaurant) {

        String sql = "UPDATE restaurant SET Name=?, CuisineType=?, DeliveryTime=?, Address=?, AdminUserId=?, Rating=?, IsActive=?,ImageURL=? WHERE RestaurantId=?";

        try {
            PreparedStatement pstmt = con.prepareStatement(sql);

            pstmt.setString(1, restaurant.getName());
            pstmt.setString(2, restaurant.getCuisineType());
            pstmt.setInt(3, restaurant.getDeliveryTime());
            pstmt.setString(4, restaurant.getAddress());
            pstmt.setInt(5, restaurant.getAdminUserId());
            pstmt.setDouble(6, restaurant.getRating());
            pstmt.setBoolean(7, restaurant.isActive());

            pstmt.setString(8, restaurant.getImageURL());

            pstmt.setInt(9, restaurant.getRestaurantId());
            

            pstmt.executeUpdate();

            System.out.println("Restaurant Updated Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteRestaurant(int restaurantId) {

        String sql = "DELETE FROM restaurant WHERE RestaurantId=?";

        try {
            PreparedStatement pstmt = con.prepareStatement(sql);

            pstmt.setInt(1, restaurantId);

            pstmt.executeUpdate();

            System.out.println("Restaurant Deleted Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public List<Restaurant> searchRestaurant(String keyword) {

        List<Restaurant> restaurants = new ArrayList<>();

        String sql =
            "SELECT DISTINCT r.* " +
            "FROM restaurant r " +
            "LEFT JOIN menu m ON r.RestaurantId = m.RestaurantId " +
            "WHERE LOWER(r.Name) LIKE ? " +
            "OR LOWER(r.CuisineType) LIKE ? " +
            "OR LOWER(m.ItemName) LIKE ? " +
            "ORDER BY r.Rating DESC";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(sql);

            String search =
                    "%" + keyword.toLowerCase() + "%";

            ps.setString(1, search);
            ps.setString(2, search);
            ps.setString(3, search);

            ResultSet rs = ps.executeQuery();

            while(rs.next()) {

                Restaurant r = new Restaurant();

                r.setRestaurantId(
                        rs.getInt("RestaurantId"));

                r.setName(
                        rs.getString("Name"));

                r.setCuisineType(
                        rs.getString("CuisineType"));

                r.setDeliveryTime(
                        rs.getInt("DeliveryTime"));

                r.setAddress(
                        rs.getString("Address"));

                r.setAdminUserId(
                        rs.getInt("AdminUserId"));

                r.setRating(
                        rs.getDouble("Rating"));

                r.setActive(
                        rs.getBoolean("IsActive"));

                r.setImageURL(
                        rs.getString("ImageURL"));

                restaurants.add(r);
            }

        }
        catch(Exception e) {

            e.printStackTrace();
        }

        return restaurants;
    }
    
    @Override
    public String getRestaurantName(int restaurantId){

        String name = "";

        try{

            Connection con =
            DBConnection.getConnection();

            PreparedStatement ps =
            con.prepareStatement(
            "select Name from restaurant where RestaurantId=?");

            ps.setInt(1, restaurantId);

            ResultSet rs =
            ps.executeQuery();

            if(rs.next()){

                name =
                rs.getString("Name");
            }

        }catch(Exception e){
            e.printStackTrace();
        }

        return name;
    }
    
}
