package com.fingertip.login.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fingertip.login.entity.UserData;
import com.fingertip.login.repository.UserDataRepository;
import com.fingertip.login.service.UserService;

import reactor.core.publisher.Mono;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	UserDataRepository userRepository;

	@Override
	public Mono<String> addUser(UserData user) {
		// TODO Auto-generated method stub
		return userRepository.findByUsername(user.getUsername()) // check if user exists
				.flatMap(existingUser -> {
					// User exists
					return Mono.just("User already present");
				}).switchIfEmpty(
						// User not found → save
						userRepository.save(user).map(savedUser -> "User saved"));

	}

	@Override
	public Mono<UserData> findUserById(long id) {
		// TODO Auto-generated method stub
		return userRepository.findById(id).switchIfEmpty(Mono.error(new Exception("No user found")));
	}

}
