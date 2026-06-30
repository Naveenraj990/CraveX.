package com.Firstapp.utility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

	private static final String URL = "jdbc:mysql://localhost:3306/food_delivery_app";
	private static final String USERNAME = "root";
	private static final String PASSWORD = "root123";
	private static Connection connection;
	
	public static Connection getConnection() {

	    try {

	        Class.forName(
	                "com.mysql.cj.jdbc.Driver");

	        connection =
	        DriverManager.getConnection(
	                URL,
	                USERNAME,
	                PASSWORD);

	        System.out.println(
	                "Database Connected Successfully");

	    }
	    catch(Exception e) {

	        e.printStackTrace();
	    }

	    return connection;
	}

}
