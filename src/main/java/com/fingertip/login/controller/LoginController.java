package com.fingertip.login.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fingertip.login.entity.UserData;
import com.fingertip.login.service.UserService;

import reactor.core.publisher.Mono;

@RestController // Indicates that the class is responsible for handling HTTP requests. as well
				// as returns the response body
@RequestMapping("/login")
public class LoginController {

	@Autowired
	UserService userService;

	// this annotation marks the method for request mapping so RequestMappingHandler
	// will map the method to url
	@PostMapping("/signup")
	public ResponseEntity<Mono<String>> registerUser(@RequestBody UserData user) {
		Mono<String> res = userService.addUser(user);
		return new ResponseEntity<Mono<String>>(res, HttpStatus.OK);
	}
	
	@GetMapping("/getUser/{userId}")
	public ResponseEntity<Mono<UserData>> getUserById(@PathVariable long userId) {
		Mono<UserData> res = userService.findUserById(userId);
		return new ResponseEntity<Mono<UserData>>(res, HttpStatus.OK);
	}

}
