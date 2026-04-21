package com.nt.app12JpaDtoMultipleJOINs.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nt.app12JpaDtoMultipleJOINs.model.Gender;
import com.nt.app12JpaDtoMultipleJOINs.repository.GenderRepository;

@RestController
@RequestMapping("gender")
public class GenderController {
	@Autowired
	private GenderRepository genderRepository;
	@PostMapping
	public Gender save(@RequestBody Gender gender) {
		return genderRepository.save(gender);
	}
	
}
