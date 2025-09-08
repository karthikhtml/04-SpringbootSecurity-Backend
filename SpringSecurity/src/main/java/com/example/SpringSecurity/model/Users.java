 package com.example.SpringSecurity.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
 
//Step-> 7 , spring security  module 3
// this user details will added in mysql database tables
//Step-8 -> create database in MySql in the name of securitydemo;

@Entity
public class Users {
	/* -----------------------------------Module - 5-------------------------------------------------*/
	//Step-1 = user Autherisation, add new field Sting role in Users class , this will decide user autherisation
	// then delete existing table users from database securitydemo in Mysql GUI by the comment "drop table users";now relauch the app revised table created without information
	//for next step go to SecurityConfiguration class to configure autherization from line no 91,92
	@Id
	private int id;
	private String username;
	private String password;
	private String role;
	
	public Users(int id, String username, String password,String role) {
		super();
		this.id = id;
		this.username = username;
		this.password = password;
		this.role= role;
		
	}
	public Users() {
		super();
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	

}
