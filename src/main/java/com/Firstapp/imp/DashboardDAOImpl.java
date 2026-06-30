package com.Firstapp.imp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.Firstapp.DAO.DashboardDAO;
import com.Firstapp.utility.DBConnection;

public class DashboardDAOImpl implements DashboardDAO {

    Connection con;

    public DashboardDAOImpl() {

        con = DBConnection.getConnection();

    }

    @Override
    public int getTotalRestaurants() {

        int count = 0;

        String sql =
                "SELECT COUNT(*) FROM restaurant";

        try {

            PreparedStatement pstmt =
                    con.prepareStatement(sql);

            ResultSet rs =
                    pstmt.executeQuery();

            if(rs.next()) {

                count = rs.getInt(1);

            }

        } catch(Exception e) {

            e.printStackTrace();

        }

        return count;
    }

    @Override
    public int getTotalUsers() {

        int count = 0;

        String sql =
                "SELECT COUNT(*) FROM user";

        try {

            PreparedStatement pstmt =
                    con.prepareStatement(sql);

            ResultSet rs =
                    pstmt.executeQuery();

            if(rs.next()) {

                count = rs.getInt(1);

            }

        } catch(Exception e) {

            e.printStackTrace();

        }

        return count;
    }

    @Override
    public int getTotalOrders() {

        int count = 0;

        String sql =
                "SELECT COUNT(*) FROM ordertable";

        try {

            PreparedStatement pstmt =
                    con.prepareStatement(sql);

            ResultSet rs =
                    pstmt.executeQuery();

            if(rs.next()) {

                count = rs.getInt(1);

            }

        } catch(Exception e) {

            e.printStackTrace();

        }

        return count;
    }

    @Override
    public double getTotalRevenue() {

        double revenue = 0;

        String sql =
                "SELECT SUM(TotalAmount) FROM ordertable";

        try {

            PreparedStatement pstmt =
                    con.prepareStatement(sql);

            ResultSet rs =
                    pstmt.executeQuery();

            if(rs.next()) {

                revenue = rs.getDouble(1);

            }

        } catch(Exception e) {

            e.printStackTrace();

        }

        return revenue;
    }

}