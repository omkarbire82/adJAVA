package com.omkar.springjpaapp.service;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.omkar.springjpaapp.dto.ContactsDTO;
import com.omkar.springjpaapp.entity.Contacts;
import com.omkar.springjpaapp.repository.ContactsRepository;


@Service
public class ContactsServiceImpl implements ContactsService{

	@Autowired
	ContactsRepository contactsRepo;
	
	@Override
	public boolean addContact(ContactsDTO dto) {
		
		Contacts contacts = new Contacts();
		BeanUtils.copyProperties(dto, contacts);
		contactsRepo.save(contacts);
		
		return true;
		
		
	}

	@Override
	public List<ContactsDTO> allContacts() {
		
		Iterator<Contacts> dbContacts = contactsRepo.findAll().iterator();
		
		ArrayList<ContactsDTO> list = new ArrayList<>();
		
		
		while(dbContacts.hasNext())
		{
			ContactsDTO dto = new ContactsDTO();
			BeanUtils.copyProperties(dbContacts.hasNext(),dto);
			list.add(dto);
			
		}
		return list;
	}

}
