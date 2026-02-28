package com.mycontacts.user;

import com.mycontacts.auth.PasswordHasher;

//User Profile with email, name, phone and password

public class UserProfile{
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
	
	public String getEmail() {return email;}

	public void setEmail(String email) {
		this.email = email;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public void setPasswordHash(String passwordHash) {
		this.passwordHash = passwordHash;
	}

	public void setAccType(String accType) {
		this.accType = accType;
	}

	@Override
	public String toString() {
		return "Name: " + name + "\n"
				+ "E-mail: " + email + "\n"
				+ "Phone: " + phone + "\n"
				+ "Account Type: " + accType + "\n";
	}
}
