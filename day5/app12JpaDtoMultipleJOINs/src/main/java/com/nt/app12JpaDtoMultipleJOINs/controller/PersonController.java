package com.nt.app12JpaDtoMultipleJOINs.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nt.app12JpaDtoMultipleJOINs.dto.PersonDTO;
import com.nt.app12JpaDtoMultipleJOINs.model.AllPersons;
import com.nt.app12JpaDtoMultipleJOINs.model.Person;
import com.nt.app12JpaDtoMultipleJOINs.repository.PersonRepository;

@RestController
@RequestMapping("person")
public class PersonController {
	@Autowired
	public PersonRepository personRepository;
	
	@PostMapping
	public Person save(@RequestBody Person person) {
		return personRepository.save(person);
	}
	@PostMapping("/saveall")
	public List<Person> saveAll(@RequestBody AllPersons allPersons) {
		
		List<Person>persons=allPersons.getPersons();
		return (List<Person>)personRepository.saveAll(persons);
	}

	@GetMapping("/all")
	public List<Person> readAll(){
		return (List<Person>) personRepository.findAll();
	}
	
	@GetMapping("/fromattedPersonUsingEducatonAndGender")
	public List<PersonDTO> readPersonFieldsFromMultipleEntities() {
	    return personRepository.readPersonFieldsFromMultipleEntities();
	}

}
