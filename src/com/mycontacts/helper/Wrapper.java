package com.mycontacts.helper;

import com.mycontacts.contacts.ContactOperations;
import com.mycontacts.user.UserProfile;

public class Wrapper {
	public UserProfile userProfile;
	public ContactOperations contactOperations;
	public Wrapper(UserProfile userProfile, ContactOperations contactOperations) {
		this.userProfile = userProfile;
		this.contactOperations = contactOperations;
	}
	
}
