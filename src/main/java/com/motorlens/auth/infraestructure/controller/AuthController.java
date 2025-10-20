package com.motorlens.auth.infraestructure.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.motorlens.auth.application.dto.RegisterGoogleDTO;
import com.motorlens.auth.application.dto.UserLoginDTO;
import com.motorlens.auth.application.dto.UserRegisterLocalDTO;
import com.motorlens.auth.application.port.in.LoginUserUseCase;
import com.motorlens.auth.application.port.in.RegisterGoogleUseCase;
import com.motorlens.auth.application.port.in.RegisterUserLocalUseCase;
import com.motorlens.auth.application.response.UserRegisterLoginResponse;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/motorlens/auth")
@RequiredArgsConstructor
public class AuthController {

	private final RegisterUserLocalUseCase registerLocal;
	private final LoginUserUseCase login;
	private final RegisterGoogleUseCase registerGoogle;
	
	@PostMapping("/register")
	ResponseEntity<UserRegisterLoginResponse> registerUserLocal(@RequestBody UserRegisterLocalDTO user) {
		String jwt = registerLocal.registerUser(user);
		
		return ResponseEntity.ok(new UserRegisterLoginResponse(jwt));
	}
	
	@PostMapping("/login")
	ResponseEntity<UserRegisterLoginResponse> loginUser(@RequestBody UserLoginDTO user) {
		String jwt = login.loginUser(user);
		
		return ResponseEntity.ok(new UserRegisterLoginResponse(jwt));
	}
	
	@PostMapping("/google")
	ResponseEntity<UserRegisterLoginResponse> registerGoogle(@RequestBody RegisterGoogleDTO tokenGoogle) {
		String jwt = registerGoogle.registerGoogleUsado(tokenGoogle.getTokenGoogle());
		
		return ResponseEntity.ok(new UserRegisterLoginResponse(jwt));
	}
}