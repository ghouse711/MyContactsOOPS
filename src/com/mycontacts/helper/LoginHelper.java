package com.mycontacts.helper;

import java.util.Scanner;

import com.mycontacts.auth.PasswordHasher;
import com.mycontacts.contacts.ContactOperations;
import com.mycontacts.repository.ContactsRepository;
import com.mycontacts.user.UserProfile;

// Handles user login flow

public class LoginHelper {
	public static Wrapper handleLogin(Scanner sc) {
		System.out.println();
		
		System.out.println("Enter your email: ");
		String email = sc.nextLine();
		
		System.out.println("Enter your password: ");
		String password = sc.nextLine();
		
		UserProfile userProfile = UserList.checkAndGetUser(email, PasswordHasher.hashPassword(password));
		if(userProfile == null) {System.out.println("Check credentials"); return null;};
		ContactOperations contactOperations = new ContactOperations(userProfile);
		ContactsRepository.contactsFileToList(userProfile, contactOperations);
		return new Wrapper(userProfile, contactOperations);
		
		
		
	}
}
