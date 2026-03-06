package com.mycontacts.user;

import java.util.ArrayList;
import java.util.UUID;

import com.mycontacts.contacts.Contact;


//User Profile with email, name, phone and password

public class UserProfile{
	private String email;
	private String name;
	private String phone;
	private String passwordHash;
	private String accType;
	private String userId;
	private ArrayList<Contact> contactList; // Added to store contact
	

    private UserProfile(Builder builder) {
        this.email = builder.email;
        this.name = builder.name;
        this.phone = builder.phone;
        this.passwordHash = builder.passwordHash;
        this.accType = builder.accType;
        this.userId = builder.userId != null ? builder.userId : UUID.randomUUID().toString();

        int capacity = "free".equalsIgnoreCase(this.accType)
                ? FreeUser.getContactLimit()
                : PremiumUser.getContactLimit();
        this.contactList = new ArrayList<>();

    }

    /** Entry point for builder */
    public static Builder builder() {
        return new Builder();
    }


    public Builder toBuilder() {
        return new Builder()
                .email(this.email)
                .name(this.name)
                .phone(this.phone)
                .passwordHash(this.passwordHash)
                .accType(this.accType)
                .userId(this.userId)
                .contacts(this.contactList); // copies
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

	
	public ArrayList<Contact> getContacts(){
		return contactList;
	}

    public static class Builder {
        private String email;
        private String name;
        private String phone;                
        private String passwordHash;
        private String accType = "free";     
        private String userId;    
        ArrayList<Contact> contactList;

        private static final String FREE = "free";
        private static final String PREMIUM = "premium";

        private static void requireNonBlank(String value, String fieldName) {
            if (value == null || value.isBlank()) {
                throw new IllegalArgumentException(fieldName + " must not be null/blank");
            }
        }

        public Builder contacts(ArrayList<Contact> contactList2) {
			return null;
		}
        public Builder email(String email) {
            this.email = email;
            return this;
        }

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder phone(String phone) {
            this.phone = phone;
            return this;
        }

        public Builder passwordHash(String passwordHash) {
            this.passwordHash = passwordHash;
            return this;
        }

        /** Accepts "free" or "premium" (case-insensitive). Defaults to "free". */
        public Builder accType(String accType) {
            if (accType != null) {
                String normalized = accType.trim().toLowerCase();
                if (!normalized.equals(FREE) && !normalized.equals(PREMIUM)) {
                    throw new IllegalArgumentException("accType must be 'free' or 'premium'");
                }
                this.accType = normalized;
            }
            return this;
        }

        /** Optional: set external userId (otherwise a UUID will be generated). */
        public Builder userId(String userId) {
            this.userId = userId;
            return this;
        }


        public UserProfile build() {
            // Validate required fields
            requireNonBlank(email, "email");
            requireNonBlank(name, "name");
            requireNonBlank(passwordHash, "passwordHash");

            // accType already normalized/defaulted
            return new UserProfile(this);
        }
    }


	
	
}
