package com.motorlens.auth.infraestructure.persistance;

import org.springframework.stereotype.Repository;

import com.motorlens.auth.application.port.out.UserRepository;
import com.motorlens.auth.domain.model.User;
import com.motorlens.auth.infraestructure.mapper.UserMapper;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class JpaUserRepository implements UserRepository {
	
	private final SpringJpaUserRepository r;
	private final UserMapper mapper;

	@Override
	public void save(User user) {		
		r.save(mapper.toEntity(user));
	}

	@Override
	public User findByEmail(String email) {
	    UserEntity entity = r.findByEmail(email);
	    User user = null;

	    if (entity != null) {
	        user = mapper.toDomain(entity);
	    }

	    return user;
	}

	@Override
	public User findByUsername(String username) {
	    UserEntity entity = r.findByUsername(username);
	    User user = null;
	    
	    if (entity != null) {
	        user = mapper.toDomain(entity);
	    }
	    
		return user;
	}

	@Override
	public boolean existsByEmail(String email) {
		return r.existsByEmail(email);
	}

	@Override
	public boolean existsByUsername(String username) {
		return r.existsByUsername(username);
	}

}
