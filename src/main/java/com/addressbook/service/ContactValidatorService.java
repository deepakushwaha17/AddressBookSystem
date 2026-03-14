package com.addressbook.service;

import java.util.regex.Pattern;

// Service to validate the Contact class zip, email and phone

public class ContactValidatorService {

	// Validate zip
	public boolean isValidZip(String zip) {
		String regex = "^[1-9][0-9]{5}$";
		if(Pattern.matches(regex, zip)) {
			return true;
		}
		return false;
	}
	
	// Validate phoneNumber
	public boolean isValidPhoneNumber(String phoneNumber) {
		String regex = "^[6-9][0-9]{9}$";
		if(Pattern.matches(regex, phoneNumber)) {
			return true;
		}
		return false;
	}
	
	// Validate email address
	public boolean isValidEmail(String email) {
		String regex = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
		if(Pattern.matches(regex, email)) {
			return true;
		}
		return false;
	}
}