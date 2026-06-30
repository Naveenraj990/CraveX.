package com.Firstapp.DAO;

import java.util.List;

import com.Firstapp.model.User;

public interface UserDAO {
	
	void addUser(User user);
	User getUser(int userid);
    void updateuser(User user);
    void deleteUser(int userid);
    List<User> getAllUser();
    User validateUser(String email, String password);
}
