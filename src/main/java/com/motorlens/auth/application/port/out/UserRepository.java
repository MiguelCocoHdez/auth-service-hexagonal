package com.motorlens.auth.application.port.out;


import com.motorlens.auth.domain.model.User;

public interface UserRepository {

	void save(User user);
	
	User findByEmail(String email);
	
	User findByUsername(String username);
	
	boolean existsByEmail(String email);
	
	boolean existsByUsername(String username);
}
