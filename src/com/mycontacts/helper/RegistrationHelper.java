package com.mycontacts.helper;

import java.io.IOException;
import java.util.Scanner;

import com.mycontacts.auth.PasswordHasher;
import com.mycontacts.contacts.ContactOperations;
import com.mycontacts.repository.ContactsRepository;
import com.mycontacts.repository.UserRepository;
import com.mycontacts.user.UserProfile;
import com.mycontacts.validation.AccountValidator;
import com.mycontacts.validation.EmailValidator;
import com.mycontacts.validation.PasswordValidator;
import com.mycontacts.validation.PhoneValidator;

// Handles Registration flow

public class RegistrationHelper {
	public static UserProfile handleRegistration(Scanner sc) throws IOException {
		System.out.println();
		
		System.out.println("Enter your name: ");
		String name = sc.nextLine();
		
		System.out.println("Enter your email: ");
		String email = sc.nextLine();
		if(!EmailValidator.checkEmail(email)) {
			System.out.println("Ensure correct format for email"); 
			return null;
		}
		
		System.out.println("Enter your phone: ");
		String phone = sc.nextLine();
		if(!PhoneValidator.checkPhone(phone)) {
			System.out.println("Ensure correct format for phone number"); 
			return null;
		}
		
		System.out.println("Enter your password: ");
		String password = sc.nextLine();
		if(!PasswordValidator.validatePassword(password)) {
			System.out.println("Password length must be of minimum 8 characters");
			return null;
		}
		
		System.out.println("Enter account type: ");
		String accType = sc.nextLine();
		accType = AccountValidator.validateAccount(accType);
		
		UserProfile userProfile = new UserProfile(email, name, phone, PasswordHasher.hashPassword(password), accType);
		UserList.addUser(email, userProfile);
		UserRepository.appendToUsersFile(userProfile);
		ContactsRepository.createContactsFile(userProfile);
		return userProfile;
	}
}
