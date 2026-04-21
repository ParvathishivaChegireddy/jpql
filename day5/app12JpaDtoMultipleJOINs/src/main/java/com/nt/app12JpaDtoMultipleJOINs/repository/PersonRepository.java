package com.nt.app12JpaDtoMultipleJOINs.repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import com.nt.app12JpaDtoMultipleJOINs.dto.PersonDTO;
import com.nt.app12JpaDtoMultipleJOINs.model.Person;

public interface PersonRepository extends CrudRepository<Person,Integer>{
	//should match the PersonDTO constructor signature(,i.e number of arguments and sequence of arguments) dis-respect of tables what ever they are coming from
	//these arguments will be copied to formal values of constructor
	@Query("SELECT new com.nt.app12JpaDtoMultipleJOINs.dto.PersonDTO"
			+ "(p.id, p.firstName, p.lastName, p.age, p.email, g.gname, e.ename) " +
	           "FROM Person p " +
	           "INNER JOIN Gender g ON p.genderId = g.id " +
	           "INNER JOIN Education e ON p.educationId = e.id")
	    List<PersonDTO> readPersonFieldsFromMultipleEntities();
}