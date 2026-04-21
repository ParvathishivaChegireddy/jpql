package com.nt.app12JpaDtoMultipleJOINs.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nt.app12JpaDtoMultipleJOINs.model.Education;
import com.nt.app12JpaDtoMultipleJOINs.repository.EducationRepository;

@RestController
@RequestMapping("education")
public class EducationController {
	@Autowired
	public EducationRepository educationRepository;
	
	@PostMapping
	public Education save(@RequestBody Education education) {
		return educationRepository.save(education);
	}
	@GetMapping
	public List<Education> readAll(){
		return (List<Education>)educationRepository.findAll();
	}

}
