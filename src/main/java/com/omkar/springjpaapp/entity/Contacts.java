package com.omkar.springjpaapp.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="contacts")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Contacts {
	
	
	@Id
	@Column(name="contactid")
	int contactId;
	
	@Column(name="firstname")
	String firstname;
	
	@Column(name="lastname")
	String lastname;
	
	@Column(name="email")
	String email;
	
	@Column(name="city")
	String city;
	
	@Column(name="pincode")
	String pincode;
	
	@Column(name="mobile")
	String mobile;
}
