package com.motorlens.auth.application.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.motorlens.auth.application.dto.UserLoginDTO;
import com.motorlens.auth.application.port.in.LoginUserUseCase;
import com.motorlens.auth.application.port.out.UserRepository;
import com.motorlens.auth.domain.model.User;
import com.motorlens.auth.infraestructure.security.JwtService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class LoginUserService implements LoginUserUseCase {
	
	private final UserRepository r;
	private final PasswordEncoder pe;
	private final JwtService js;

	@Override
	public String loginUser(UserLoginDTO login) {
		User user;
		
		if(login.getEmailOrUsername().contains("@")) {
			user = r.findByEmail(login.getEmailOrUsername());
		} else {
			user = r.findByUsername(login.getEmailOrUsername());
		}
		
		if(user == null) {
			throw new IllegalArgumentException("Usuario no registrado");
		}
		
		if(!pe.matches(login.getPassword(), user.getPassword())) {
			throw new IllegalArgumentException("Contraseña incorrecta");
		}
		
		String jwt = js.generateToken(
				org.springframework.security.core.userdetails.User.withUsername(user.getEmail())
				.password(user.getPassword())
				.authorities("USER")
				.build());
		
		return jwt;
	}

}
