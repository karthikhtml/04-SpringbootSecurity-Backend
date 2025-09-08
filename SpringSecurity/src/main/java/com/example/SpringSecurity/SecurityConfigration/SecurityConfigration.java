package com.example.SpringSecurity.SecurityConfigration;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.bind.annotation.PostMapping;

//Module - 1 -> SecurityConfigration

// this class for override default behavior of spring security and customize user convenience

//by using this configurations our web page now runs without any user authentication credentials, we can customize this authentication in following steps

// thing we are going to do in this customization
//1. CSRF Disable
    // Same Site strict
    // Session - stateless
//2.pre requireties - Functional interfaces and lambda expression


@Configuration     // this annotation denotes that is configurable, 
@EnableWebSecurity    //this annotation denotes to spring security to enable configuration
public class SecurityConfigration {
	
	@Bean // if any class denoted as @Configuration, need to set anyone method in @Bean annotation
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		
		//step-1 // disable CSRF
		
		 /* -------step-1-----------*/
		/*http.csrf(customizer ->customizer.disable()); */ // this method disable csrf
		/* --------step-1----------*/
		
		// step-2  -> when redirect to each resources(mapping with extension), cookies forworded to each pages, 
		  //but these cookies should not shared to third party links like payment gateway to stop this need to set configuration in application.properties 
		 //step -3  go to -> application. properties
		  //its very useful when using payment method to avoid cookies to that page
		
		 //step-4 - create authorization
		 /* -------step-4-----------*/
		/*http.authorizeHttpRequests(request -> request.anyRequest().authenticated());*/
		/* -------step-4-----------*/
		// this method authorize every request and get details(cookies) from all resources
		
		//step-5
		// this method authorize login page credentials, with this port access get denied
		
		//after step 7-> if we run @GetMapping("/") method , it would give result of HTML page as response
		
		// since skip this step-5 after step - 7  
		/* -------step-5-----------*/
		//http.formLogin(Customizer.withDefaults()); // not needed in chaining
		/* -------step-5-----------*/
		
		//step-6 -> to avoid HTML page response from above page, we can set below method to get default response from API like postman
		
		/* -------step-6-----------*/
		//http.httpBasic(Customizer.withDefaults());
		/* -------step-6-----------*/
		// now if we run postman we get regular response
		
		//step-7 
		// this method create new session id each time , but due to new session ID creation each time we can't login from default page @GetMapping("/")
		// to avoid this we can skip step 5 -> http.formLogin(Customizer.withDefaults());, now we can login and new session will generated for each endpoints 
		/* -------step-7-----------*/
		//http.sessionManagement(session->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
		/* -------step-7-----------*/
		
		// step-8
		//above implemented all http method seams very clumsy, to refactor our code looks simple we can use chaining
		 
		// step-8 -> chain this .build() in end of this method
	//	return   http.build();
		
		return	http.csrf(customizer ->customizer.disable())
				  /* -----------------------------------Module - 5-------------------------------------------------*/
		 //Step-2 , configure requestMatchers for autherization
		 
		    .authorizeHttpRequests(request -> request
		    		.requestMatchers("/admin/**").hasRole("ADMIN")// access to ADMIN level ultimate access to everything
		    		.requestMatchers("/user/**").hasAnyRole("ADMIN","USER")//access to USER limited level,Same accessable by ADMIN - this is optional
		    		.requestMatchers("/public/**").permitAll()//public pages no autherization required
		 //Step-3 -> create PasswordHasher class in springsecurity package to create hashing password,and one ADMIN role user detail in MySQL manually
		 //now we can use admin username and password to access all request since admin level no need to set explicit extension,  every request authorized
		 // next go to UserController class in controller package to change postmapping into admin previllage @PostMapping("/admin/addUser") in line no 23   		
		    		.anyRequest().authenticated())
		    .httpBasic(Customizer.withDefaults())
		    .sessionManagement(session->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
		    .build();
	}
	
	
	/* -----------------------------------Module - 2-------------------------------------------------*/
	
	//Module - 2 -> SecurityConfigration for Handle multiple user authentication with username and password
	  
	  //Step-1 -> create method to return UserDetailsService, its an interface, since we can create class through this and return object from that class
	  //flow -> UserDetailsService(interface) = new InMemoryUserDetailsManager(class) (UserDetails(interface) user1 = User(class),UserDetails(interface) user1 = User(class)) ;
	 
	
	/* @Bean
	  public UserDetailsService userDetailsService() {
	  // Step-2 -> create UserDetails interface to create User class
		   UserDetails user1 = User
				               .withDefaultPasswordEncoder()//encrypt password but deprecated
				               .username("karthik") //username
				               .password("1234") // password must be in string
				               .roles("admin") // define role of user like admin or users 
				               .build(); // build tool
		   UserDetails user2 = User
	                           .withDefaultPasswordEncoder()
	                           .username("guru") 
	                           .password("1234") 
	                           .roles("user") 
	                           .build(); 
		   UserDetails user3 = User
	                           .withDefaultPasswordEncoder()
	                           .username("saran") 
	                           .password("1234") 
	                           .roles("Head") 
	                           .build();
		 // Step-3 -> create new arraylist of users to pass that list into InMemoryUserDetailsManager(users) class
		   // now if we access our page through default mapping with username and password in application.properties it wont work
		   //instead it give access to below users credentials
		   
		   List<UserDetails> users = new ArrayList<>();
		   users.add(user1);
		   users.add(user2);
		   users.add(user3);
				               
		  return new InMemoryUserDetailsManager(users);
		  
	  } */
	  
	  /* -----------------------------------Module - 2-------------------------------------------------*/
	  
	  
	  /* -----------------------------------Module - 3-------------------------------------------------*/
	   
	//scope of Module 3 => In module-2, configuration created to access the page by each user, in this every user authentication is unauthorized.
	    //to make every object authentication into Authorized , we can setup Authentication provider which match user details from Database
	    // project flow => unAuthenticated Object -> Authenticated provider -> Authenticated Object
	   // to implement this need to skip module-2
	//Step-> 5
	//for method in step -4 needs to pass argument of object instance, since create new Class that implements UserDetailsService interface, then we can pass this in step -4
	//please create new class in the name of MyUserDetailsService and make that implements UserDetailsService
	@Autowired
	UserDetailsService userDetailsService;
   //Step-> 1
	@Bean
	 public AuthenticationProvider authenticationProvider() {
	// DaoAuthenticationProvider is Authenticator to check user details from Data base
	  //It’s an implementation of AuthenticationProvider in Spring Security.
	  //It is responsible for authenticating a user using a UserDetailsService and a PasswordEncoder
	  //DAO here stands for Data Access Object → it retrieves user details (username, password, roles) from a database (or any persistent storage).
     // Calls the UserDetailsService to load the user by username 
		//Step-> 2
	  DaoAuthenticationProvider provider = new DaoAuthenticationProvider(); 
	//Step-> 3
	  //Bcrypt password encoder  -
	  // for password encryption , must need create diffrent controller and service to post username and password in DB
	  // for thid module please create UserController class in controller package and follow up instruction 
	  provider.setPasswordEncoder(new BCryptPasswordEncoder(10)); //this step decrypt user password and argument value 10 must match with step 6 
	//Step-> 4
	  //for this step we have to give UserDetailsService reference in top - follow Step 5 above
	  provider.setUserDetailsService(userDetailsService);
	  
	  return provider;
 }
}
