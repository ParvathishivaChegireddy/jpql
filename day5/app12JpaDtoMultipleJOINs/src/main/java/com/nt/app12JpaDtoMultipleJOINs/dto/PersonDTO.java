package com.nt.app12JpaDtoMultipleJOINs.dto;


public class PersonDTO {
	private Integer id;
	private String firstName;
	private String lastName;
	private Integer age;
	private String email;
	private String gname;
	private String qualification;
	
	public PersonDTO(Integer id, String firstName, String lastName, Integer age, String email, String gname,String qualification) {
		super();
		this.id = id;
		this.firstName = firstName;
		this.lastName = lastName;
		this.age = age;
		this.email = email;
		this.gname = gname;
		this.qualification = qualification;
	}
	public Integer getId() {
		return id;
	}
	public String getFirstName() {
		return firstName;
	}
	public String getLastName() {
		return lastName;
	}
	public Integer getAge() {
		return age;
	}
	public String getEmail() {
		return email;
	}
	public String getGname() {
		return gname;
	}

	public String getQualification() {
		return qualification;
	}

}
