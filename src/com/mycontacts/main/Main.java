package com.mycontacts.main;
import java.util.*;

import com.mycontacts.contacts.ContactOperations;
import com.mycontacts.exceptions.InvalidContactFieldException;
import com.mycontacts.exceptions.InvalidContactIndexException;
import com.mycontacts.helper.LoginHelper;
import com.mycontacts.helper.PostLoginHelper;
import com.mycontacts.helper.RegistrationHelper;
import com.mycontacts.helper.Wrapper;
import com.mycontacts.repository.UserRepository;
import com.mycontacts.user.UserProfile;

import java.io.*;

/**
 * MyContactsApp
 * Main entry point. Handles the interactive menu loop and managing user sessions.
 * 
 * User creates an account with email, password, and profile information.
 * User class with encapsulation (private fields), validation logic, password hashing
 * User logs in with credentials to access their contact list.
 * Authentication interface, concrete implementations (BasicAuth, OAuth), polymorphism
 * User updates profile information, changes password, or manages preferences.
 * User class with setter methods, validation encapsulated in methods
 * User adds a new contact with name, phone numbers, email addresses, and optional fields.
 * Contact class hierarchy (Person, Organization), composition (Contact has PhoneNumber, Email objects)
 * User views complete information of a specific contact.
 * Getter methods, toString() override for display formatting
 * Setter methods with validation, copy constructor for creating modified versions
 * User can now remove contacts
 * User can perform operations on multiple contacts (delete, tag, export).
 * User can search contacts by name, phone, email, or tags.
 * SearchCriteria interface to help the same
 * User can apply multiple filters (by tag, date added etc..)
 * User can create custom tags (Family, Work, Friends) for organizing contacts.
 * User can assign tags to contacts.
 * 
 * @author Developer
 * @version 12.0
 */


public class Main {
	public static void main(String args[]) throws IOException, InvalidContactIndexException, InvalidContactFieldException {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("============================");
		System.out.println("WELCOME TO MYCONTACTS APP!!");
		System.out.println("============================");
		System.out.println();
		
		UserRepository.usersFileToMap();
		
		while(true) {
			
			System.out.println("Choose a number to proceed further\n"
					+ "1. Register\n"
					+ "2. Login\n"
					+ "3. Exit");
			
			String firstChoice = sc.nextLine();
			
			if(firstChoice.equals("1")) {
				UserProfile userProfile = RegistrationHelper.handleRegistration(sc);
				if(userProfile == null) continue;
				System.out.println("Account created successfully!!\n"
						+ "You may login again to access your profile");
				
			}
			
			else if(firstChoice.equals("2")) {
				Wrapper res = LoginHelper.handleLogin(sc);
				if(res == null) continue;
				UserProfile userProfile = res.userProfile;
				ContactOperations contactOperations = res.contactOperations;
				System.out.println("Logged in successfully");
				PostLoginHelper.handleLoggedInUser(userProfile, contactOperations, sc);
				
			}
			
			else break;
		}
		
		
	}
}
