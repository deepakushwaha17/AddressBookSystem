package com.addressbook.entities;

import java.util.*;

public class AddressBook {
	
	private String bookName;
	private List<Contact> contacts;
	
	public AddressBook(String bookName) {
		this.bookName = bookName;
		this.contacts = new ArrayList<>();
	}

	public String getBookName() {
		return bookName;
	}

	public List<Contact> getContacts() {
		return contacts;
	} 
}