package com.motorlens.auth.application.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.motorlens.auth.application.dto.UserRegisterLocalDTO;
import com.motorlens.auth.application.port.in.RegisterUserLocalUseCase;
import com.motorlens.auth.application.port.out.UserRepository;
import com.motorlens.auth.domain.model.User;
import com.motorlens.auth.infraestructure.security.JwtService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RegisterUserLocalService implements RegisterUserLocalUseCase {
	
	private final UserRepository r;
	private final PasswordEncoder pe;
	private final JwtService js;

	@Override
	public String registerUser(UserRegisterLocalDTO user) {
		String password = pe.encode(user.getPassword());
		
		if(r.existsByEmail(user.getEmail())) {
			throw new IllegalArgumentException("El email ya esta registrado");
		}
		
		if(r.existsByUsername(user.getUsername())) {
			throw new IllegalArgumentException("El nombre de usuario ya esta en uso");
		}
		
		r.save(User.createLocalUser(user.getUsername(), user.getEmail(), password));
		
		String jwt = js.generateToken(
				org.springframework.security.core.userdetails.User.withUsername(user.getEmail())
				.password(password)
				.authorities("USER")
				.build());
		
		return jwt;
	}

}
