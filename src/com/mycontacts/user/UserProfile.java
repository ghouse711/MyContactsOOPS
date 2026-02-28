package com.mycontacts.user;

//User Profile with email, name, phone and password

public class UserProfile {
	private String email;
	private String name;
	private String phone;
	private String password;
	
	public UserProfile(String email, String name, String phone, String password) {
		
		this.email = email;
		this.name = name;
		this.phone = phone;
		this.password = password;
	}
}
