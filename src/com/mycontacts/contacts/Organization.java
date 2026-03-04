package com.mycontacts.contacts;

import java.util.HashSet;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

// Organization contact

public class Organization implements Contact{
	private String name;
	private String phone;
	private String email;
	private LocalDate dateAdded;
	private HashSet<String> tags;
	private static String type = "organization";
	private int frequency;
	
	
	public Organization(String name, String phone, String email) {
		this.name = name;
		this.phone = phone;
		this.email = email;
		this.tags = new HashSet<>();
		tags.add("organization");
		dateAdded = LocalDate.now();
		frequency = 0;
		
	}
	public Organization(String name, String phone, String email, String tagg, String dateAdded, String frequency) {
		this.name = name;
		this.phone = phone;
		this.email = email;
		this.tags = new HashSet<>();
		String[] tegs = tagg.split(",");
		for(String teg: tegs) {
			tags.add(teg);
		}
		this.dateAdded = LocalDate.parse(dateAdded, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
		this.frequency = Integer.parseInt(frequency);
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
				+ "Type: " + type + "\n"
				+ "Tags: " + this.getTags()+"\n"
				+ "Date Added: " + this.getDate() + "\n"
				+ "Contact Frequency: " + this.getFrequency() + "\n";  
	}

	@Override
	public String getTags() {
	    if (tags == null || tags.isEmpty()) return "";
	    return String.join(",", tags);
	}
	@Override
	public boolean checkTag(String teg) {
		return tags.contains(teg);
	}
	@Override
	public String getDate() {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
		String dateStr = dateAdded.format(formatter);
		return dateStr;
	}
	@Override
	public void addTag(String tag) {
		tags.add(tag);
		
	}
	@Override
	public int getFrequency() {
		return frequency;
	}
	@Override
	public void incFrequency() {
		frequency++;
		
	}




}
