package com.mycontacts.main;
import java.util.*;

import com.mycontacts.helper.LoginHelper;
import com.mycontacts.helper.PostLoginHelper;
import com.mycontacts.helper.RegistrationHelper;
import com.mycontacts.repository.UserRepository;
import com.mycontacts.user.UserProfile;

import java.io.*;

/**
 * MyContactsApp
 * Main entry point. Handles the interactive menu loop and managing user sessions.
 * 
 * Description: User creates an account with email, password, and profile information.
 * OOP Concepts: User class with encapsulation (private fields), validation logic, password hashing
 * Description: User logs in with credentials to access their contact list.
 * OOP Concepts: Authentication interface, concrete implementations (BasicAuth, OAuth), polymorphism
 * Description: User updates profile information, changes password, or manages preferences.
 * OOP Concepts: User class with setter methods, validation encapsulated in methods
 * Description: User adds a new contact with name, phone numbers, email addresses, and optional fields.
 * OOP Concepts: Contact class hierarchy (Person, Organization), composition (Contact has PhoneNumber, Email objects)
 * Description: User views complete information of a specific contact.
 * OOP Concepts: Getter methods, toString() override for display formatting
 * OOP Concepts: Setter methods with validation, copy constructor for creating modified versions
 * Design Patterns: Command Pattern for undo/redo functionality, Memento Pattern for state preservation
 * 
 * @author Developer
 * @version 6.0
 */


public class Main {
	public static void main(String args[]) throws IOException {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("============================");
		System.out.println("WELCOME TO MYCONTACTS APP!!");
		System.out.println("============================");
		System.out.println();
		
		UserRepository.usersFileToMap();
//		System.out.println(UserList.getHashMapContents());
		
		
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
				UserProfile userProfile = LoginHelper.handleLogin(sc);
				if(userProfile == null) continue;
				System.out.println("Logged in successfully");
				PostLoginHelper.handleLoggedInUser(userProfile, sc);
				
			}
			
			else break;
		}
		
		
	}
}
