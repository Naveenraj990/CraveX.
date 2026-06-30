package com.Firstapp.test;

import com.Firstapp.imp.DashboardDAOImpl;

public class DashboardTest {

    public static void main(String[] args) {

        System.out.println("Program Started");

        DashboardDAOImpl dao = new DashboardDAOImpl();

        System.out.println("DAO Created");

        System.out.println("Restaurants = " + dao.getTotalRestaurants());

        System.out.println("Users = " + dao.getTotalUsers());

        System.out.println("Orders = " + dao.getTotalOrders());

        System.out.println("Revenue = " + dao.getTotalRevenue());

        System.out.println("Program Finished");
    }
}