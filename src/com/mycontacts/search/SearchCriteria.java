package com.mycontacts.search;


public interface SearchCriteria {
	public String searchContacts(int field, String value);
	public String searchByName(String value);
	public String searchByPhone(String value);
	public String searchByEmail(String value);
	public String searchByTag(String value);
}