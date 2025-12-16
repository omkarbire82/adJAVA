package com.omkar.springjpaapp;

import java.util.List;
import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import com.omkar.springjpaapp.dto.ContactsDTO;
import com.omkar.springjpaapp.service.ContactsService;

@SpringBootApplication(scanBasePackages= {"com.omkar.springjpaapp.service"})
@EnableJpaRepositories(basePackages = {"com.omkar.springjpaapp.repository"})
@EntityScan(basePackages = {"com.omkar.springjpaapp.entity"})
public class FirstjpaappApplication implements CommandLineRunner {

	@Autowired
	ContactsService contactsService;
	
	public static void main(String[] args) {
		SpringApplication.run(FirstjpaappApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Enter Firstname");
		String fn = scanner.next();
		
		System.out.println("Enter Lastname");
		String ln = scanner.next();
		
		System.out.println("Enter email");
		String email = scanner.next();
		
		System.out.println("Enter city");
		String ct = scanner.next();
		
		System.out.println("Enter postal code");
		String pn = scanner.next();
		
		System.out.println("Enter mobile number");
		String mb = scanner.next();
		
		ContactsDTO dto = new ContactsDTO(1,fn,ln,email,ct,pn,mb);
		contactsService.addContact(dto);
		
		scanner.close();
	}
	
	private void showAll()
	{
		List<ContactsDTO> allContacts = contactsService.allContacts();
		
		for(ContactsDTO dto : allContacts)
		{
			System.out.println(dto);
		}
	}

}
