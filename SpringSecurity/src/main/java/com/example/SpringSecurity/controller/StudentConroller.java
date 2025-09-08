package com.example.SpringSecurity.controller;

import java.util.*;


import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.SpringSecurity.model.Student;

import jakarta.servlet.http.HttpServletRequest;



@RestController
public class StudentConroller {
	
	
	List<Student> students = new ArrayList<>(
			Arrays.asList(
					 new Student(1,"karthik","Java"),
					 new Student(2,"Ram","CCNA"),
					 new Student(3,"guru","Javascript")
					 )
			);
	@GetMapping("/")
	public String homePage(HttpServletRequest request) { // this method get the session ID
		return "Welcome home, you are authorized"+ "your session ID "+ request.getSession().getId();
	}
	@GetMapping("/csrf-token")
	public CsrfToken getCsrfToken(HttpServletRequest request) { // this method get the CSRF(cross site request forgery) token
		                                                        
		return (CsrfToken) request.getAttribute("_csrf");
	}
	@GetMapping("/students")
	public List<Student> getStudentsDetails() {
		return students;
	}
	
	@PostMapping("/students")
	public String addStudentsDetails(@RequestBody Student student) { // while post, set header name(key) and token id(value) from  @GetMapping("/csrf-token") method
		   students.add(student);
		return "Details added successfully";
	}
	
	@GetMapping("/public/demo")
	public String publicPage() {
		return "Public Page";
	} 
	
	@GetMapping("/public/about")
	public String aboutPage() {
		return "About Page";
	} 
	@GetMapping("/public/info")
	public String infoPage() {
		return "Info Page";
	}
}
