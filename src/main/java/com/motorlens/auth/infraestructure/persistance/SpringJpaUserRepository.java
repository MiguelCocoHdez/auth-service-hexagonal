package com.motorlens.auth.infraestructure.persistance;


import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringJpaUserRepository extends JpaRepository<UserEntity, Long> {

	UserEntity findByEmail(String email);
	
	UserEntity findByUsername(String username);
	
	boolean existsByEmail(String email);
	
	boolean existsByUsername(String username);
}
