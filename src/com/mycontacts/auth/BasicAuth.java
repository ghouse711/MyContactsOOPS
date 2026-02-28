package com.mycontacts.auth;

import com.mycontacts.helper.UserList;
import com.mycontacts.user.UserProfile;

public class BasicAuth {
	public static UserProfile basicAuth(String email, String password) {
		if(!UserList.getHashMapContents().containsKey(email)) return null;
		if(UserList.getHashMapContents().get(email).getPasswordHash().equals(password)) return UserList.getHashMapContents().get(email);
		return null;
		
	}
}
