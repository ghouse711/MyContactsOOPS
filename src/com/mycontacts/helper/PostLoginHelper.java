package com.mycontacts.helper;

import java.io.IOException;
import java.util.Scanner;

import com.mycontacts.auth.PasswordHasher;
import com.mycontacts.contacts.ContactOperations;
import com.mycontacts.contacts.Organization;
import com.mycontacts.contacts.Person;
import com.mycontacts.exceptions.InvalidContactFieldException;
import com.mycontacts.exceptions.InvalidContactIndexException;
import com.mycontacts.repository.ContactsRepository;
import com.mycontacts.repository.UserRepository;
import com.mycontacts.user.UserProfile;
import com.mycontacts.validation.AccountValidator;
import com.mycontacts.validation.EmailValidator;
import com.mycontacts.validation.PasswordValidator;
import com.mycontacts.validation.PhoneValidator;

// Handles application flow for logged in users

public class PostLoginHelper {
	public static void handleLoggedInUser(UserProfile userProfile, ContactOperations contactOperations, Scanner sc) throws IOException, InvalidContactIndexException, InvalidContactFieldException {
		System.out.println();

		while(true) {
			System.out.println("Choose a number to proceed further\n"
					+ "1. Manage Profile\n"
					+ "2. Manage Contacts\n"
					+ "3. Logout");
			String secondChoice = sc.nextLine();
			if(secondChoice.equals("1")) {
				profileOperator(userProfile, sc);

			}
			else if(secondChoice.equals("2")) {
				contactsOperator(userProfile, contactOperations, sc);

			}
			else break;

		}

	}

	public static void profileOperator(UserProfile userProfile, Scanner sc) throws IOException {
		while (true) {
			System.out.println();
			System.out.println("Choose a number to proceed further\n" 
					+ "1. View Profile Info\n"
					+ "2. Edit Profile Info\n" 
					+ "3. Back");
			String thirdChoice = sc.nextLine();
			if (thirdChoice.equals("1")) System.out.println(userProfile);
			else if (thirdChoice.equals("2")) {
				System.out.println();
				System.out.println("Choose a field to modify\n"
						+ "1. Name\n"
						+ "2. Email\n"
						+ "3. Phone\n"
						+ "4. Account Type\n"
						+ "5. Password\n"
						+ "6. Back");
				String fourthChoice = sc.nextLine();

				if(fourthChoice.equals("1")) {
					System.out.println("Enter the new name: ");
					String newName = sc.nextLine();
					userProfile.setName(newName);
					UserRepository.rewriteUsersFile();
					System.out.println("Name updated Sucessfully!!");
				}
				else if(fourthChoice.equals("2")) {
					System.out.println("Enter the new E mail: ");
					String newEmail = sc.nextLine();
					if(EmailValidator.checkEmail(newEmail)) {
						String oldEmail = userProfile.getEmail();
						UserList.removeUser(oldEmail);
						userProfile.setEmail(newEmail);
						UserList.addUser(newEmail, userProfile);
						UserRepository.rewriteUsersFile();
						System.out.println("Email updated sucessfully");
					}
					else {
						System.out.println("Invalid Email");
					}

				}
				else if(fourthChoice.equals("3")) {
					System.out.println("Enter the new phone number: ");
					String newPhone = sc.nextLine();
					if(PhoneValidator.checkPhone(newPhone)) {
						userProfile.setPhone(newPhone);
						UserRepository.rewriteUsersFile();
						System.out.println("Phone updated sucessfully");
					}
					else {
						System.out.println("Invalid phone");
					}
				}
				else if(fourthChoice.equals("4")) {
					System.out.println("Enter the new account type: ");
					String newAccType = sc.nextLine();
					userProfile.setAccType(AccountValidator.validateAccount(newAccType));
					UserRepository.rewriteUsersFile();
					System.out.println("Account type updated successfully");
				}
				else if(fourthChoice.equals("5")) {
					System.out.println("Enter the new password: ");
					String newPassword = sc.nextLine();
					System.out.println("Enter the new password again: ");
					String newPassword2 = sc.nextLine();
					if(!newPassword.equals(newPassword2)) System.out.println("Passwords do not match");
					else if(PasswordValidator.validatePassword(newPassword)) {
						userProfile.setPasswordHash(PasswordHasher.hashPassword(newPassword));
						UserRepository.rewriteUsersFile();
						System.out.println("Password Updated Sucessfully");
					}
					else {
						System.out.println("Password length must be of minimum 8 characters");
					}

				}


			} 
			else break;
		}
	}

	public static void contactsOperator(UserProfile userProfile, ContactOperations contactOperations, Scanner sc) throws InvalidContactIndexException, InvalidContactFieldException, IOException {
		System.out.println();
		while (true) {
			System.out.println("Choose a number to proceed further\n" 
					+ "1. View Contacts\n"
					+ "2. Add Contact\n"
					+ "3. Delete Contact\n"
					+ "4. Modify Contact\n"
					+ "5. Export Contacts\n"
					+ "6. Search Contacts\n"
					+ "7. Get Contacts sorted by Date\n"
					+ "8. Search by many filters\n"
					+ "9. Add a new tag\n"
					+ "10. Contact someone\n"
					+ "11. Sort by contact frequency\n" 
					+ "12. Back");
			String thirdChoice = sc.nextLine();
			if (thirdChoice.equals("1")) {
				contactOperations.displayContacts();
			} 
			else if (thirdChoice.equals("2")) {
				System.out.println("Enter the name of the new Contact: ");
				String name = sc.nextLine();
				System.out.println("Enter the email of the new Contact: ");
				String email = sc.nextLine();
				System.out.println("Enter the phone number of the new Contact: ");
				String phone = sc.nextLine();
				System.out.println("Enter the type of the new Contact: ");
				String type = sc.nextLine().toLowerCase();
				if(type.equals("organization")) {
					
					contactOperations.addContact(new Organization(name, phone, email));
					ContactsRepository.addContactsToFile(userProfile, new Organization(name, phone, email));
				}
				else {
					contactOperations.addContact(new Person(name, phone, email));
					ContactsRepository.addContactsToFile(userProfile, new Person(name, phone, email));
				}
				System.out.println("Contact added successfully");

			} 
			else if(thirdChoice.equals("3")) {
				contactOperations.displayContacts();
				System.out.println("Choose  contact (number): ");
				int idx = sc.nextInt() -1;
				contactOperations.deleteContact(idx);
				ContactsRepository.rewriteContactsFile(userProfile);
				
			}
			else if(thirdChoice.equals("4")) {
				contactOperations.displayContacts();
				System.out.println("Choose a contact (number): ");
				int idx = sc.nextInt() -1;
				System.out.println("Choose a field to modify: \n"
						+ "1. Name\n"
						+ "2. Phone\n"
						+ "3. Email");
				int field = sc.nextInt() -1;
				sc.nextLine();
				System.out.println("Enter the new value: ");
				String value = sc.nextLine();

				contactOperations.modifyContact(idx, field, value);
				ContactsRepository.rewriteContactsFile(userProfile);

			}
			else if(thirdChoice.equals("5")) {
				System.out.println("You can find your contacts file in\n"
						+ "src/data/contacts/"+userProfile.getUserId()+".txt");
			}
			else if(thirdChoice.equals("6")) {
				System.out.println("Choose a field to search with: \n"
						+ "1. Name\n"
						+ "2. Phone\n"
						+ "3. Email\n"
						+ "4. Tag");
				int field = sc.nextInt() -1;
				System.out.println("Enter the value to search with: \n");
				sc.nextLine();
				String value = sc.nextLine();
				System.out.println("Fetched Contacts: ");
				System.out.println(contactOperations.searchContacts(field, value));
				
			}
			else if(thirdChoice.equals("7")) System.out.println(contactOperations.sortByDate());
			else if(thirdChoice.equals("8")) {
				System.out.println("Type the field value you want to add beside the fields, empty if none\n");
				ContactWrapper value = new ContactWrapper();
				System.out.println("Name: ");
				value.name = sc.nextLine();
				System.out.println("Phone: ");
				value.phone = sc.nextLine();
				System.out.println("Email: ");
				value.email = sc.nextLine();
				System.out.println("Tag: ");
				value.tag = sc.nextLine();
				System.out.println("Date: ");
				value.date = sc.nextLine();
				System.out.println("Fetched Values:\n"
						+ contactOperations.searchByMany(value));
			}
			else if(thirdChoice.equals("9")) {
				contactOperations.displayContacts();
				System.out.println("Choose a contact (number): ");
				int idx = sc.nextInt() -1;
				System.out.println("Enter the new tag name: ");
				sc.nextLine();
				String tag = sc.nextLine();
				contactOperations.addTag(idx, tag);
				ContactsRepository.rewriteContactsFile(userProfile);
				System.out.println("Tag added successfully");
				
			}
			else if(thirdChoice.equals("10")) {
				contactOperations.displayContacts();
				System.out.println("Choose a contact (number) to contact: ");
				int idx = sc.nextInt() -1;
				contactOperations.contactOne(idx);
				ContactsRepository.rewriteContactsFile(userProfile);
				
			}
			else if(thirdChoice.equals("11")) System.out.println(contactOperations.sortByFrequency());
			else break;
		}

	}

}
