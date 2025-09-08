package com.example.SpringSecurity.model;


public class Student {
	
	private int rno;
	private String name;
	private String technology;
	
	public Student(int rno, String name, String technology) {
		super();
		this.rno = rno;
		this.name = name;
		this.technology = technology;
	}
	
	/**
	 * @return the rno
	 */
	public int getRno() {
		return rno;
	}
	/**
	 * @param rno the rno to set
	 */
	public void setRno(int rno) {
		this.rno = rno;
	}
	/**
	 * @return the name
	 */
	public String getName() {
		return name;
	}
	/**
	 * @param name the name to set
	 */
	public void setName(String name) {
		this.name = name;
	}
	/**
	 * @return the technology
	 */
	public String getTechnology() {
		return technology;
	}
	/**
	 * @param technology the technology to set
	 */
	public void setTechnology(String technology) {
		this.technology = technology;
	}
	

}
