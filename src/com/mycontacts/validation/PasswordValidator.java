package com.mycontacts.validation;

// validates password

public class PasswordValidator {
	public static boolean validatePassword(String password) {
		if(password.length()>=8) return true;
		return false;
	}
}
