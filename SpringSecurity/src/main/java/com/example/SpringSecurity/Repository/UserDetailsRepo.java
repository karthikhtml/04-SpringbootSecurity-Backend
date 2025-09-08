package com.example.SpringSecurity.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.SpringSecurity.model.Users;

//Step-> 6 , spring security  module 3
//please add required dependencies for JPA and MySql drivers from spring initializer 
//Create new Entity class Users in model package for JpaRepository
@Repository
public interface UserDetailsRepo extends JpaRepository<Users, Integer> {
	//Step-> 10
	// abstract method for service layer to access data from DB, now go to MyUserDetailsService class to implement this method
	Users getByUsername(String username);

}
