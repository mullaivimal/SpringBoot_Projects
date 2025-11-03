package com.example.library_management_System.service;

import java.util.List;

import com.example.library_management_System.entity.User;

public interface UserService {

	User saveUser(User User);
	
	List<User> getAllUsers();
	
	User getUserById(long id);
	
	User updateUser(long id, User User);
	
	void deleteUser(long id);
}
