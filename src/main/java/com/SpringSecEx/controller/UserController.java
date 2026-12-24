package com.SpringSecEx.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.SpringSecEx.model.Users;
import com.SpringSecEx.service.UserService;

@RestController
public class UserController {
	
	@Autowired
	private UserService service;
	
	@PostMapping("/register")
	public Users register(@RequestBody Users user) {
		 System.out.println("REGISTER API CALLED");
		return service.register(user);
	}
	

	@PostMapping("/login")
	public String login(@RequestBody Users user) {
		
		return service.verify(user);

	}

}
