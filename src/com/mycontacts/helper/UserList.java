package com.mycontacts.helper;

import java.util.HashMap;

import com.mycontacts.auth.BasicAuth;
import com.mycontacts.user.UserProfile;

// Centralized userlist, a hashmap that maps email to user profile

public class UserList {
	private static final HashMap<String, UserProfile> userList = new HashMap<>();
	
	public static void addUser(String email, UserProfile userProfile) {
		userList.put(email, userProfile);
	}
	
	public static UserProfile checkAndGetUser(String email, String password) {
		return BasicAuth.basicAuth(email, password);
	}
	
	public static void removeUser(String email) {
		userList.remove(email);
	}
	
	public static HashMap<String, UserProfile> getHashMapContents() {
		return userList;
	}
}
