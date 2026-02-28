package com.mycontacts.helper;

import java.util.HashMap;

import com.mycontacts.user.UserProfile;

// Centralized userlist, a hashmap that maps email to user profile

public class UserList {
	private static final HashMap<String, UserProfile> userList = new HashMap<>();
	
	public static void addUser(String email, UserProfile userProfile) {
		userList.put(email, userProfile);
	}
	
	public static UserProfile checkAndGetUser(String email, String password) {
		if(!userList.containsKey(email)) return null;
		if(userList.get(email).getPasswordHash().equals(password)) return userList.get(email);
		return null;
	}
	
	public static void removeUser(String email) {
		userList.remove(email);
	}
}
