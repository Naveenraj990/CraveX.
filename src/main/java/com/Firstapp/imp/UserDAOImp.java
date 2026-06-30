package com.Firstapp.imp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.Firstapp.DAO.UserDAO;
import com.Firstapp.model.User;
import com.Firstapp.utility.DBConnection;

public class UserDAOImp implements UserDAO {

	public static Timestamp currenTime;
	Connection con ;
    static User user = new User();
    PreparedStatement pstmt;

	@Override
	public void addUser(User user) {
		
		
	     String INSERT_QUERY = "INSERT INTO user(username,password,email,address,"
				               + "role,createddate,lastlogindate) "
				               + "values(?,?,?,?,?,?,?)";
		 con = DBConnection.getConnection();
		
		 currenTime = new Timestamp(System.currentTimeMillis());
		
		try {
			
		    pstmt = con.prepareStatement(INSERT_QUERY);
			pstmt.setString(1,user.getUsername());
			pstmt.setString(2,user.getPassword());
			pstmt.setString(3,user.getEmail());
			pstmt.setString(4,user.getAddress());
			pstmt.setString(5,user.getRole());
			pstmt.setTimestamp(6,currenTime);
			pstmt.setTimestamp(7,currenTime);
			
			int i=pstmt.executeUpdate();
			System.out.println(i);
			
		
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	@Override
	public void deleteUser(int userid) {
		String DELETE_QUERY = "DELETE FROM user "
				              + "WHERE userid = ?";
		try {
			 con = DBConnection.getConnection();
			 pstmt = con.prepareStatement(DELETE_QUERY);
			 pstmt.setInt(1, userid);
			
			int i=pstmt.executeUpdate();
			System.out.println(i+" Row removed");
		
		
		
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
				
		
	}

	@Override
	public User getUser(int userid) {
		User users =null;
		String SELECT_USER = "SELECT * FROM user"
				+ " WHERE userid =?";
		
		    con = DBConnection.getConnection();
			
			try {
				pstmt = con.prepareStatement(SELECT_USER);
				pstmt.setInt(1, userid);
				
				ResultSet i=pstmt.executeQuery();
			//	System.out.println("-------------------------------------------------------------------------------------------------------------------------");
				while(i.next()) {
					    int id  =	i.getInt("userid");
						String uname=	i.getString("username");
						String pass =	i.getString("password");
						String email =	i.getString("email");
						String add =	i.getString("address");
						String role =	i.getString("role");
						Timestamp cdate =i.getTimestamp("createddate");
						Timestamp ldate =i.getTimestamp("lastlogindate");
				  	users = new User(id,uname,pass,email,add,role,cdate,ldate);
				}
				//.out.println("-------------------------------------------------------------------------------------------------------------------------");

				
				
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		
		return users;
	}

	@Override
	public void updateuser(User user) {

	    String UPDATE_QUERY =
	            "UPDATE user SET Username=?, Email=?, Address=?, Role=?, LastLoginDate=? WHERE UserId=?";

	    con = DBConnection.getConnection();

	    try {

	        pstmt = con.prepareStatement(UPDATE_QUERY);

	        pstmt.setString(1, user.getUsername());
	        pstmt.setString(2, user.getEmail());
	        pstmt.setString(3, user.getAddress());
	        pstmt.setString(4, user.getRole());
	        pstmt.setTimestamp(5, new Timestamp(System.currentTimeMillis()));
	        pstmt.setInt(6, user.getUserid());

	        int rows = pstmt.executeUpdate();

	        if (rows > 0) {
	            System.out.println(rows + " Row(s) Updated Successfully");
	        } else {
	            System.out.println("User Not Updated");
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	}
	@Override
	public List<User> getAllUser() {
		
		List<User> users = new ArrayList<>();
		String SELECT_USER = "SELECT * FROM user";
		
		    con = DBConnection.getConnection();
			
			try {
				
				pstmt = con.prepareStatement(SELECT_USER);
				
				
				ResultSet i=pstmt.executeQuery();
				//System.out.println("-------------------------------------------------------------------------------------------------------------------------");
				while(i.next()) {
					
					User user = new User();
						user.setUserid(i.getInt("userid"));	
						user.setUsername(i.getString("username"));
						user.setPassword(i.getString("password"));
						user.setEmail(i.getString("email"));
						user.setAddress(i.getString("address"));
						user.setRole(i.getString("role"));
						user.setCreatedDate(i.getTimestamp("createddate"));
						user.setLastLoginDate(i.getTimestamp("lastlogindate"));
						
						users.add(user);
				}
			//	System.out.println("-------------------------------------------------------------------------------------------------------------------------");

				System.out.println("Total users "+users.size());
				
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		
		return users;
	}
	
	@Override
	public User validateUser(
	String email,
	String password) {

	
	User user = null;

	String sql =
	"SELECT * FROM user WHERE email=? AND password=?";

	try {

	    Connection con =
	    DBConnection.getConnection();

	    PreparedStatement pstmt =
	    con.prepareStatement(sql);

	    pstmt.setString(1, email);
	    pstmt.setString(2, password);

	    ResultSet rs =
	    pstmt.executeQuery();

	    if(rs.next()) {

	        user = new User();

	        user.setUserid(
	        rs.getInt("userid"));

	        user.setUsername(
	        rs.getString("username"));

	        user.setEmail(
	        rs.getString("email"));

	        user.setAddress(
	        rs.getString("address"));

	        user.setRole(
	        rs.getString("role"));

	        user.setPassword(
	        rs.getString("password"));
	        
	        System.out.println("Role = " + user.getRole());
	    }

	} catch(Exception e) {

	    e.printStackTrace();
	}

	return user;
	

	}

	

}
