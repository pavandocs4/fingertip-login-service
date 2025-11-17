package com.fingertip.login.repository;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import com.fingertip.login.entity.UserData;
import reactor.core.publisher.Mono;

@Repository
public interface UserDataRepository extends ReactiveCrudRepository<UserData, Long> {
	
	Mono<UserData> findByUsername(String username);

}
