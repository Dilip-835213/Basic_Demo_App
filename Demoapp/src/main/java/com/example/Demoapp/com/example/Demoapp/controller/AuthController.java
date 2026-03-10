package com.example.Demoapp.com.example.Demoapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Demoapp.com.example.Demoapp.entity.User;
import com.example.Demoapp.com.example.Demoapp.repository.UserRepository;

@RestController
@RequestMapping("/auth")
public class AuthController {
	
	@Autowired
	UserRepository userRepository;
	
	@PostMapping("/register")
	public String register(@RequestBody User user){
		userRepository.save(user);
		return "User Registered Successfully";
	}

}
