package com.mycontacts.search;

import com.mycontacts.helper.ContactWrapper;

public interface SearchCriteria {
	public String searchContacts(int field, String value);
	public String searchByName(String value);
	public String searchByPhone(String value);
	public String searchByEmail(String value);
	public String searchByTag(String value);
	public String searchByMany(ContactWrapper value);
}