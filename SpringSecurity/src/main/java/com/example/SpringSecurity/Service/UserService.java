package com.example.SpringSecurity.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.SpringSecurity.Repository.UserDetailsRepo;
import com.example.SpringSecurity.model.Users;

@Service
public class UserService {
	//Step -> 6 - this step encypt our password, create below BCryptPasswordEncoder object instance and pass argument 10 is optional
	BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder(10);
    
	//Step -> 4 - after created this method make autowire repo class to access default methods in JPA repository 
	@Autowired
	UserDetailsRepo userDetailsRepo;
	public void addUser(Users user) {
		//Step -> 5 - this usual step to save our user details in our EB, now we can this in postman tool
		// while testing in postman tool, set Post method with requestbody in format of User class and set authentication of existing details in DB
		//Step -> 7 - this method encrypt password and save in DB, now check in post man, if success then check MySql table with encrypted password
		//after step 7 if user enter direct password it wont authorize since its encrypted, we have to make configuration to decrypt
		// to decrypt go to SecurityConfigration class on line no 167
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		userDetailsRepo.save(user);
		
	}

}
