package com.mycontacts.contacts;

// Organization contact

public class Organization implements Contact{
	private String name;
	private String phone;
	private String email;
	private static String type = "organization";
	
	
	public Organization(String name, String phone, String email) {
		this.name = name;
		this.phone = phone;
		this.email = email;
		
	}
	
	public String getName() {
		return name;
	}
	@Override
	public void setName(String name) {
		this.name = name;
	}
	public String getPhone() {
		return phone;
	}
	@Override
	public void setPhone(String phone) {
		this.phone = phone;
	}
	public String getEmail() {
		return email;
	}
	@Override
	public void setEmail(String email) {
		this.email = email;
	}
	@Override
	public String getType() {
		return type;
	}
	
	public String toString() {
		return "Name: " + name +"\n"
				+ "Phone: " + phone + "\n"
				+ "Email: " + email + "\n"
				+ "Type: " + type + "\n"; 
	}




}
