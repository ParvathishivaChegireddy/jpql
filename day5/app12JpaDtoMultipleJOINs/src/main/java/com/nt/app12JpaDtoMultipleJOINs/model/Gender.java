package com.nt.app12JpaDtoMultipleJOINs.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Gender {
	@Id
	private Integer id;
	private String gname;
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getGname() {
		return gname;
	}
	public void setGname(String gname) {
		this.gname = gname;
	}
	
}
