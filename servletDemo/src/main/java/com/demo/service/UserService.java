package com.demo.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import com.demo.model.User;

public class UserService {

	private Map<Integer, User> userDb;
	
	public UserService() {

	userDb = new HashMap<>();
	}

	public User createUser(User user) {

		userDb.put(user.getId(), user);
		
		
		return user;
	}

	public User getUserById(Integer id) {
	 	return userDb.getOrDefault(id,null);
	}

	public List<User> getAllUsers() {

		List<User> userResp = new ArrayList<User>();
		
		for(User user : userDb.values()) {
			userResp.add(user);
		}
		return userResp;
		
	}

	public User updateUser(Integer id, User userReq) {
		return userDb.replace(id, userReq);
				
		
	}
}
