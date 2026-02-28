package com.mycontacts.validation;

// validates user account type

public class AccountValidator {
	public static String validateAccount(String accType) {
		if(accType.toLowerCase().equals("premium")) return "premium";
		return "free";
	}
}
