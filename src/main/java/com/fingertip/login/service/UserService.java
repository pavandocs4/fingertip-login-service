package com.fingertip.login.service;

import org.springframework.stereotype.Service;

import com.fingertip.login.entity.UserData;

import reactor.core.publisher.Mono;

/*Diff between interface and abstract class.
1. interface object cannot be invoked while abstract class invocation is possible by constructor
2. Interface dont support the constructor
3. by default methods are public abstract in interface
4. interface has default method which is not there in abstract class
5. subclass cannot extends the multiple abstract classes where it can implements multiple interfaces.
6. scope of data members in interface is public static final where in abstract class its default(package-private)
*/

@Service
public interface UserService {
	
	public Mono<String> addUser(UserData user);
	public Mono<UserData> findUserById(long id);
	 
}

