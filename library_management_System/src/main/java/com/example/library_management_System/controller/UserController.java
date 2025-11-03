package com.example.library_management_System.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.library_management_System.entity.Profile;
import com.example.library_management_System.entity.User;
import com.example.library_management_System.service.UserService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@Tag(name = "User API", description = "CRUD operation on User")
public class UserController {

	@Autowired
	private UserService userService;

	@PostMapping("/users")
	@Operation(summary = "Save User")
	public User createUser(@RequestBody User user) {
		
		Profile profile = user.getProfile();
		if(profile!=null)
			profile.setUser(user);
		return userService.saveUser(user);
	}
	
	@GetMapping("/users")
	@Operation(summary = "Get All Users")
	public List<User> printAllUsers(){
		return userService.getAllUsers();
	}
	
	@GetMapping("/users/{id}")
	@Operation(summary = "Get User By ID")
	public User printUserByID(@PathVariable("id") long id) {
		return userService.getUserById(id);
	}
	
	@PutMapping("/users/{id}")
	@Operation(summary = "Update User By ID")
	public User updateUser(@PathVariable("id") long id,@RequestBody User user) {
		return userService.updateUser(id, user);
	}
	
	@DeleteMapping("/users/{id}")
	@Operation(summary = "Delete User By ID")
	public void deleteUser(@PathVariable long id) {
		userService.deleteUser(id);
	}

}