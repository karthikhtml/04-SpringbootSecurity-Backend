package com.example.SpringSecurity;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordHasher {
	public static void main(String[] args) {
		BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(10);
		String password = "1234";
		String hashedPassword = encoder.encode(password);
		System.out.println(hashedPassword+": ");
	}

}
