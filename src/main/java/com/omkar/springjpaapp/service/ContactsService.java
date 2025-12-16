package com.omkar.springjpaapp.service;

import java.util.List;

import com.omkar.springjpaapp.dto.ContactsDTO;

public interface ContactsService {

	public boolean addContact(ContactsDTO dto);
	public List<ContactsDTO> allContacts(); 
}
