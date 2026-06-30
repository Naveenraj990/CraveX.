package com.Firstapp.imp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

import com.Firstapp.DAO.MenuDAO;
import com.Firstapp.model.Menu;
import com.Firstapp.utility.DBConnection;

public class MenuDAOImpl implements MenuDAO {

    static Connection con;

    public MenuDAOImpl() {
        con = DBConnection.getConnection();
    }

    public MenuDAOImpl(int i) {
		// TODO Auto-generated constructor stub
	}

	@Override
    public void addMenu(Menu menu) {

		String sql =
				"INSERT INTO menu(RestaurantId, ItemName, Description, Price, IsAvailable, Category, ImageURL) VALUES(?,?,?,?,?,?,?)";
    try {
        PreparedStatement pstmt = con.prepareStatement(sql);

        pstmt.setInt(1, menu.getRestaurantId());
        pstmt.setString(2, menu.getItemName());
        pstmt.setString(3, menu.getDescription());
        pstmt.setDouble(4, menu.getPrice());
        pstmt.setBoolean(5, menu.isAvailable());
        pstmt.setString(6, menu.getCategory());
        pstmt.setString(7, menu.getImageURL());

        pstmt.executeUpdate();

       

    } catch (Exception e) {
        e.printStackTrace();
    }
   }
    @Override
    public  Menu getMenu(int menuId) {

    Menu menu = null;

    String sql = "SELECT * FROM menu WHERE MenuId=?";

    try {
        PreparedStatement pstmt = con.prepareStatement(sql);

        pstmt.setInt(1, menuId);

        ResultSet rs = pstmt.executeQuery();

        if(rs.next()) {

            menu = new Menu();

            menu.setMenuId(rs.getInt("MenuId"));
            menu.setRestaurantId(rs.getInt("RestaurantId"));
            menu.setItemName(rs.getString("ItemName"));
            menu.setDescription(rs.getString("Description"));
            menu.setPrice(rs.getDouble("Price"));
            menu.setAvailable(rs.getBoolean("IsAvailable"));
            menu.setCategory(rs.getString("Category"));
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return menu;

    }

    @Override
    public List getMenusByRestaurant(int restaurantId) {

    List<Menu> menuList = new ArrayList<>();

    String sql = "SELECT * FROM menu WHERE RestaurantId=?";

    try {
        PreparedStatement pstmt = con.prepareStatement(sql);

        pstmt.setInt(1, restaurantId);

        ResultSet rs = pstmt.executeQuery();

        while(rs.next()) {

            Menu menu = new Menu();

            menu.setMenuId(rs.getInt("MenuId"));
            menu.setRestaurantId(rs.getInt("RestaurantId"));
            menu.setItemName(rs.getString("ItemName"));
            menu.setDescription(rs.getString("Description"));
            menu.setPrice(rs.getDouble("Price"));
            menu.setAvailable(rs.getBoolean("IsAvailable"));
            menu.setCategory(rs.getString("Category"));
            menu.setImageURL(rs.getString("ImageURL"));

            menuList.add(menu);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return menuList;

    }

    @Override
    public void updateMenu(Menu menu) {

    	String sql =
    			"UPDATE menu SET RestaurantId=?, ItemName=?, Description=?, Price=?, IsAvailable=?, Category=?, ImageURL=? WHERE MenuId=?";

    try {
        PreparedStatement pstmt = con.prepareStatement(sql);

        pstmt.setInt(1, menu.getRestaurantId());
        pstmt.setString(2, menu.getItemName());
        pstmt.setString(3, menu.getDescription());
        pstmt.setDouble(4, menu.getPrice());
        pstmt.setBoolean(5, menu.isAvailable());
        pstmt.setString(6, menu.getCategory());
        pstmt.setString(7, menu.getImageURL());
        pstmt.setInt(8, menu.getMenuId());

        pstmt.executeUpdate();

        System.out.println("Menu Updated Successfully");

    } catch (Exception e) {
        e.printStackTrace();
    }

    }

    @Override
    public void deleteMenu(int menuId) {

    String sql = "DELETE FROM menu WHERE MenuId=?";

    try {
        PreparedStatement pstmt = con.prepareStatement(sql);

        pstmt.setInt(1, menuId);

        pstmt.executeUpdate();

        System.out.println("Menu Deleted Successfully");

    } catch (Exception e) {
        e.printStackTrace();
    }

    }
    
    @Override
    public List<Menu> getAllMenus() {

        List<Menu> menuList = new ArrayList<>();

        String sql = "SELECT * FROM menu";

        try {

            PreparedStatement pstmt =
                    con.prepareStatement(sql);

            ResultSet rs =
                    pstmt.executeQuery();

            while(rs.next()) {

                Menu menu = new Menu();

                menu.setMenuId(rs.getInt("MenuId"));
                menu.setRestaurantId(rs.getInt("RestaurantId"));
                menu.setItemName(rs.getString("ItemName"));
                menu.setDescription(rs.getString("Description"));
                menu.setPrice(rs.getDouble("Price"));
                menu.setAvailable(rs.getBoolean("IsAvailable"));
                menu.setCategory(rs.getString("Category"));
                menu.setImageURL(rs.getString("ImageURL"));

                menuList.add(menu);

            }

        } catch(Exception e) {

            e.printStackTrace();

        }

        return menuList;
    }
    public LinkedHashMap<String,Integer> getTopSellingItems(){

        LinkedHashMap<String,Integer> map=new LinkedHashMap<>();

        String sql=
        "SELECT m.ItemName,COUNT(*) total "+
        "FROM orderitem oi "+
        "JOIN menu m ON oi.MenuId=m.MenuId "+
        "GROUP BY oi.MenuId "+
        "ORDER BY total DESC LIMIT 5";

        try{

            PreparedStatement ps=con.prepareStatement(sql);

            ResultSet rs=ps.executeQuery();

            while(rs.next()){

                map.put(rs.getString("ItemName"),
                        rs.getInt("total"));

            }

        }catch(Exception e){

            e.printStackTrace();

        }

        return map;
    }
}