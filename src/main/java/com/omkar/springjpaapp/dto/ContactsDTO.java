package com.omkar.springjpaapp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ContactsDTO {

	int contactId;

	String firstname;

	String lastname;
	
	String email;

	String city;

	String pincode;

	String mobile;
}
