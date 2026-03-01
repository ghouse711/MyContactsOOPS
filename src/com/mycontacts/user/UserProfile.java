package com.mycontacts.user;

import java.util.ArrayList;
import java.util.UUID;

import com.mycontacts.contacts.Contact;
import com.mycontacts.exceptions.InvalidContactFieldException;
import com.mycontacts.exceptions.InvalidContactIndexException;
import com.mycontacts.validation.EmailValidator;
import com.mycontacts.validation.PhoneValidator;

//User Profile with email, name, phone and password

public class UserProfile{
	private String email;
	private String name;
	private String phone;
	private String passwordHash;
	private String accType;
	private String userId;
	private ArrayList<Contact> contactList; // Added to store contact
	

	public UserProfile(String email, String name, String phone, String passwordHash, String accType) {

		this.email = email;
		this.name = name;
		this.phone = phone;
		this.passwordHash = passwordHash;
		this.accType = accType;
		this.userId = UUID.randomUUID().toString(); 
		this.contactList = new ArrayList<>((accType.equals("free") ? FreeUser.getContactLimit() : PremiumUser.getContactLimit()));

	}
	public UserProfile(String email, String name, String phone, String passwordHash, String accType, String userId) {

		this.email = email;
		this.name = name;
		this.phone = phone;
		this.passwordHash = passwordHash;
		this.accType = accType;
		this.userId = userId;
		this.contactList = new ArrayList<>((accType.equals("free") ? FreeUser.getContactLimit() : PremiumUser.getContactLimit()));
	}

	public String getPasswordHash() {return passwordHash;}

	public String getEmail() {return email;}

	public String getUserId() {return userId;}

	public String getName() {return name;}

	public String getPhone() {return phone;}

	public String getAccType() {return accType;}

	public void setEmail(String email) {this.email = email;}

	public void setName(String name) {this.name = name;}

	public void setPhone(String phone) {this.phone = phone;}

	public void setPasswordHash(String passwordHash) {this.passwordHash = passwordHash;}

	public void setAccType(String accType) {this.accType = accType;}

	@Override
	public String toString() {
		return "Name: " + name + "\n"
				+ "E-mail: " + email + "\n"
				+ "Phone: " + phone + "\n"
				+ "Account Type: " + accType + "\n";
	}
	public void displayContacts() {
		System.out.println(contactsToString());

	}
	public String contactsToString() {
		String res = "";
		int num = 0;
		for(Contact con: contactList) {
			res += "(" + (num+1) +")\n";
			res += con.toString();
			res += "\n";
		}
		return res;
	}
	
	public ArrayList<Contact> getContacts(){
		return contactList;
	}

	public void addContact(Contact contact) {
		contactList.add(contact);
	}

	public void modifyContact(int idx, int field, String value) throws InvalidContactIndexException, InvalidContactFieldException {

		try {
			if (idx < 0 || idx >= contactList.size()) {
				throw new InvalidContactIndexException(idx);
			}

			// field: 0=name, 1=phone, 2=email (since you subtract 1 at input time)
			if (field < 0 || field > 2) {
				throw new InvalidContactFieldException(field);
			}


			if (field == 1) { // phone
				if (!PhoneValidator.checkPhone(value)) {
					throw new IllegalArgumentException("Phone number format is invalid.");
				}
			} else if (field == 2) { // email
				if (!EmailValidator.checkEmail(value)) {
					throw new IllegalArgumentException("Email format is invalid.");
				}
			}

			if (field == 0) {
				contactList.get(idx).setName(value);
			} else if (field == 1) {
				contactList.get(idx).setPhone(value);
			} else {
				contactList.get(idx).setEmail(value);
			}

			System.out.println("Contact modified successfully!!");
		} catch (InvalidContactIndexException e) {
			System.out.println(e.getMessage());
		} catch (InvalidContactFieldException e) {
			System.out.println(e.getMessage());
		}

	}

	public void deleteContact(int idx) throws InvalidContactIndexException {
		try {
			if (idx < 0 || idx >= contactList.size()) {
				throw new InvalidContactIndexException(idx);
			}
			contactList.remove(idx);

			System.out.println("Contact deleted successfully!!");
		} catch (InvalidContactIndexException e) {
			System.out.println(e.getMessage());
		}
	}
}
