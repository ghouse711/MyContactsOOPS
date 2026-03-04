package com.mycontacts.contacts;

import java.util.ArrayList;
import java.util.Comparator;

import com.mycontacts.exceptions.InvalidContactFieldException;
import com.mycontacts.exceptions.InvalidContactIndexException;
import com.mycontacts.helper.ContactWrapper;
import com.mycontacts.search.ContactSorter;
import com.mycontacts.search.SearchCriteria;
import com.mycontacts.user.UserProfile;
import com.mycontacts.validation.EmailValidator;
import com.mycontacts.validation.PhoneValidator;
// Handles all contact operations including searching

public class ContactOperations implements SearchCriteria, ContactSorter{
	UserProfile userProfile;
	ArrayList<Contact> contactList;
	public ContactOperations(UserProfile userProfile) {
		this.userProfile = userProfile;
		this.contactList = userProfile.getContacts();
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
			num++;
		}
		return res;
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
	@Override
	public String searchContacts(int field, String value) {
		value = value.toLowerCase();
		try {
			if (field < 0 || field > 3) {
				throw new InvalidContactFieldException(field);
			}
			if(field == 0) return searchByName(value);
			if(field == 1) return searchByPhone(value);
			if(field == 2) return searchByEmail(value);
			else return searchByTag(value);
			
		}
		catch(InvalidContactFieldException e) {
			System.out.println(e.getMessage());
		}
		return null;
		
	}
	@Override
	public String searchByName(String value) {
		String res = "";
		for(Contact contact: contactList) {
			if(contact.getName().equals(value)) res+=contact.toString();
		}
		return res;
	}
	@Override
	public String searchByPhone(String value) {
		String res = "";
		for(Contact contact: contactList) {
			if(contact.getPhone().equals(value)) res+=contact.toString();
		}
		return res;}
	@Override
	public String searchByEmail(String value) {
		String res = "";
		for(Contact contact: contactList) {
			if(contact.getEmail().equals(value)) res+=contact.toString();
		}
		return res;}
	@Override
	public String searchByTag(String value) {
		String res = "";
		for(Contact contact: contactList) {
			if(contact.getName().equals(value)) res+=contact.toString();
		}
		return res;}
	@Override
	public String sortByDate() {
		contactList.sort(Comparator.comparing(Contact::getDate));
		String res = "";
		for(Contact contact: contactList) {
			res += contact.toString() + "\n";
		}
		return res;
		
	}
	@Override
	public String searchByMany(ContactWrapper value) {
		String res = "";
		for(Contact contact: contactList) {
			if(!(value.name).equals("") && !contact.getName().equals(value.name)) continue;
			if(!(value.phone).equals("") && !contact.getPhone().equals(value.phone)) continue;
			if(!(value.email).equals("") && !contact.getEmail().equals(value.email)) continue;
			if(!(value.tag).equals("") && !contact.checkTag(value.tag)) continue;
			if(!(value.date).equals("") && !contact.getDate().equals(value.date)) continue;
			res += contact.toString() +"\n";
		}
		return res;
		
	}
	public void addTag(int idx, String tag) {
		try {
			if(idx<0 || idx>= contactList.size()) throw new InvalidContactIndexException(idx);
			contactList.get(idx).addTag(tag);
		}
		catch(Exception e){
			System.out.println(e.getMessage());
		}
		
	}
	
	public void contactOne(int idx) {
		
		try {
			if (idx < 0 || idx >= contactList.size()) {
				throw new InvalidContactIndexException(idx);
			}
			contactList.get(idx).incFrequency();

			System.out.println("Contacted successfully!!");
		} catch (InvalidContactIndexException e) {
			System.out.println(e.getMessage());
		}
		
	}
	
	@Override
	public String sortByFrequency() {
		contactList.sort(Comparator.comparing(Contact::getFrequency));
		String res = "";
		for(Contact contact: contactList) {
			res+=contact.toString() + "\n";
		}
		return res;
	}
}
