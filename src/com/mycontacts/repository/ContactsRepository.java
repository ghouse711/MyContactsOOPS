package com.mycontacts.repository;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;

import com.mycontacts.contacts.Contact;
import com.mycontacts.contacts.ContactOperations;
import com.mycontacts.contacts.Organization;
import com.mycontacts.contacts.Person;
import com.mycontacts.user.UserProfile;

public class ContactsRepository {
	private static final Path rootDir = Path.of("data/contacts");
	
	public static void createContactsFile(UserProfile userprofile) throws IOException {
		if(!Files.exists(rootDir)) Files.createDirectories(rootDir);
		Path contactsFile = rootDir.resolve(userprofile.getUserId()+".txt");
		Files.createFile(contactsFile);
		try (BufferedWriter w = Files.newBufferedWriter(contactsFile, StandardCharsets.UTF_8)) {
			w.write("#  name  #  phone  #  email  #  type  #  tags  #  date added  #  frequency");
			w.newLine();
		}
		catch (Exception e){
			System.out.println(e.getMessage());
		}
		
	}
	
	public static void contactsFileToList(UserProfile userProfile, ContactOperations contactOperations) {
		Path contactsFile = rootDir.resolve(userProfile.getUserId()+".txt");
		try (BufferedReader r = Files.newBufferedReader(contactsFile, StandardCharsets.UTF_8)) {
			String line;
			while ((line = r.readLine()) != null) {
				if (line.isBlank() || line.startsWith("#")) continue;
				
				String[] p = line.split("  #  ");
				if (p.length < 5) continue;
				if(p[3].equals("organization")) {
					contactOperations.addContact(new Organization(p[0], p[1], p[2], p[4], p[5], p[6]));
				}
				else {
					contactOperations.addContact(new Person(p[0], p[1], p[2], p[4], p[5], p[6]));
					
				}
			}
		}
		catch (Exception e){
			System.out.println(e.getMessage());
		}
		
	}
	
	public static void addContactsToFile(UserProfile userProfile, Contact contact) throws IOException {
		String line = String.join("  #  ", 
				contact.getName(), 
				contact.getPhone(), 
				contact.getEmail(), 
				contact.getType(), 
				contact.getTags(),
				contact.getDate(),
				""+contact.getFrequency());
		Path contactsFile = rootDir.resolve(userProfile.getUserId()+".txt");
		try (BufferedWriter w = Files.newBufferedWriter(contactsFile, StandardCharsets.UTF_8,
				StandardOpenOption.APPEND)) {
			w.write(line);
			w.newLine();
		}catch (Exception e){
			System.out.println(e.getMessage());
		}
		
	}
	
	public static void rewriteContactsFile(UserProfile userProfile) throws IOException {
		Path contactsFile = rootDir.resolve(userProfile.getUserId()+".txt");
		Path tmp = Files.createTempFile(contactsFile.getParent(), "contacts-", ".tmp");
		try (BufferedWriter w = Files.newBufferedWriter(tmp, StandardCharsets.UTF_8)) {
			w.write("# name  #  phone  #  email  #  type  #  tags  #  date added  #  frequency");
			w.newLine();
			for (Contact contact: userProfile.getContacts()) {
				if (contact == null) continue;
				String line = String.join("  #  ", 
						contact.getName(), 
						contact.getPhone(), 
						contact.getEmail(), 
						contact.getType(), 
						contact.getTags(),
						contact.getDate(),
						""+contact.getFrequency());

				w.write(line);
				w.newLine();
			}
		}catch (Exception e){
			System.out.println(e.getMessage());
		}

		Files.move(tmp, contactsFile,
				StandardCopyOption.REPLACE_EXISTING,
				StandardCopyOption.ATOMIC_MOVE);
	}
}
