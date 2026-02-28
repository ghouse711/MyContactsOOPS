package com.mycontacts.user;

import com.mycontacts.auth.PasswordHasher;

//User Profile with email, name, phone and password

public class UserProfile {
	private String email;
	private String name;
	private String phone;
	private String passwordHash;
	private String accType;
	
	public UserProfile(String email, String name, String phone, String passwordHash, String accType) {
		
		this.email = email;
		this.name = name;
		this.phone = phone;
		this.passwordHash = passwordHash;
		this.accType = accType;
		
	}
	
	public String getPasswordHash() {return passwordHash;}
}
