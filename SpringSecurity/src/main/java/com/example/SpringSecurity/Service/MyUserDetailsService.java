package com.example.SpringSecurity.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.SpringSecurity.Repository.UserDetailsRepo;
import com.example.SpringSecurity.model.UserPrincipal;
import com.example.SpringSecurity.model.Users;

//spring security  module 3 , create class MyUserDetailsService in service package and  implements UserDetailsService
//Step-> 6 
// further we are going to connect with Database, hence create repository interface UserDetailsRepo inside repository package
@Service
public class MyUserDetailsService implements UserDetailsService{
	
	//Step-> 9
	//Service layer create business logics need to connect with repository layer, hence Autowire repository reference
	//please go to UserDetailsRepo and create abstract method reference to access username and password
	@Autowired
	UserDetailsRepo userDetailsRepo;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		//Step-> 11 , this method return Users type class since stored in users instance
		Users user  =userDetailsRepo.getByUsername(username);
		if(user == null) {
			throw new UsernameNotFoundException("User not found");
		}
		//Step-> 12 , we can't directly return UserDetails , since its interface, then we have to create new class UserPrincipal in model package
		// this UserPrincipal class will implement our UserDetails and return object, please create UserPrincipal in model package
		
		//Step-> 13 -> return new UserPrincipal instance and pass arugument as user
		return new UserPrincipal(user);
	}

}
 