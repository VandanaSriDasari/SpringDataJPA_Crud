package com.dvs.beans;

public class MovieBean {

	private Integer id;
	private String name;
	
	
	public MovieBean() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	@Override
	public String toString() {
		return "MovieBean [id=" + id + ", name=" + name + "]";
	}
	
	
}
