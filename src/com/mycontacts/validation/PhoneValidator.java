package com.mycontacts.validation;

// validates phone number

public class PhoneValidator {
	public static boolean checkPhone(String phone) {
		if(phone == null) return false;
		String regex = "^(\\\\+91[- ]?|0)?[6-9][0-9]{9}$";
		return phone.matches(regex);
	}
}
