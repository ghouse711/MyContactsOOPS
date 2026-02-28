package com.mycontacts.main;
import java.util.*;

import com.mycontacts.helper.LoginHelper;
import com.mycontacts.helper.PostLoginHelper;
import com.mycontacts.helper.RegistrationHelper;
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

 * @author Developer
 * @version 3.0
 */


public class Main {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("============================");
		System.out.println("WELCOME TO MYCONTACTS APP!!");
		System.out.println("============================");
		System.out.println();
		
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
