package com.omkar.springjpaapp.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.omkar.springjpaapp.entity.Contacts;

@Repository
public interface ContactsRepository extends CrudRepository<Contacts,Integer>{
	
	

}
