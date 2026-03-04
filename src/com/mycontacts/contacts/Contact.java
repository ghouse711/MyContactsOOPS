package com.mycontacts.contacts;

// Interface for contact types

public interface Contact {
	public void setPhone(String phone);
	public void setEmail(String email);
	public void setName(String name);
	
	public String getPhone();
	public String getEmail();
	public String getName();
	public String getType();
	public String getTags();
	public boolean checkTag(String teg);
	public int getFrequency();	
	public String getDate();
	
	public String toString();
	
	public void addTag(String tag);
	public void incFrequency();
	
	
}
