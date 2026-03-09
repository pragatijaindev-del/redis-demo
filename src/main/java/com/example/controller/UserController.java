package com.example.controller;

import java.util.Map;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.entity.User;
import com.example.repository.UserDao;

@RestController
@RequestMapping("/users")
public class UserController {
	
	@Autowired
	private UserDao userDao;
	
	
	@PostMapping
	public User createUser (@RequestBody User user) {
		user.setUserId(UUID.randomUUID().toString());
		return userDao.save(user);
		
	}
	
	// fetching user
	
	@GetMapping("/{userId}")
	public User getUser(@PathVariable ("userId") String userId) {
		return userDao.get(userId);
		
	}
	
	//fetching all user
	
	@GetMapping 
	
	public Map <Object,Object>getAll(){
		return userDao.findAll();
		
	}
	
	//delete user using id
	@DeleteMapping("/{userId}") 
	
	public void deleteUser( @PathVariable String userId) {
		userDao.delete(userId);
	}
	

}
