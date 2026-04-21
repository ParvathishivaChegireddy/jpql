package com.nt.app12JpaDtoMultipleJOINs.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Education {
	@Id
	private Integer id;
	private String ename;

	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getEname() {
		return ename;
	}
	public void setEname(String ename) {
		this.ename = ename;
	}
	
}
