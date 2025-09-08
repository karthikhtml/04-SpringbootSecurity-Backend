package com.example.SpringSecurity.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.SpringSecurity.Service.UserService;
import com.example.SpringSecurity.model.Users;

/* -----------------------------------Module - 4-------------------------------------------------*/

// this module 4 in spring security configuration here, we are going to encrypt password and post it to database with username
// its best practice save our password from malicious attack

//Step -> 1 - create this controller class and follow up service and repo

@RestController
public class UserController {
	//Step -> 2 - create UserService class in service package for service layer and reference that in controller by autowire method
	@Autowired
	UserService userService;
	// Module- 5(user autherisation) Step-4 -> change mapping request into "/admin/addUser" from "addUser", now Admin only has authorization to add user details in DB
	// next we have to give authority for user for that go to UserPrincipal class in model change line no 21, now we can add user through post request
	@PostMapping("/admin/addUser")
	public String addUser(@RequestBody Users user) {
		//Step -> 3 - create this method in UserService class, go to UserService class for next step
		userService.addUser(user);
		return "User credentialing details successfully added in database";
	}

}
