package com.motorlens.auth.application.service;

import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import com.google.api.client.googleapis.auth.oauth2.GoogleIdToken;
import com.google.api.client.googleapis.auth.oauth2.GoogleIdTokenVerifier;
import com.motorlens.auth.application.port.in.RegisterGoogleUseCase;
import com.motorlens.auth.application.port.out.UserRepository;
import com.motorlens.auth.domain.model.User;
import com.motorlens.auth.infraestructure.security.JwtService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RegisterGoogleService implements RegisterGoogleUseCase {
	
	private final UserRepository r;
	private final JwtService js;
	private final GoogleIdTokenVerifier v;

	@Override
	public String registerGoogle(OAuth2UserRequest userGoogle) { // Este seria para apps web
		OAuth2User user = new DefaultOAuth2UserService().loadUser(userGoogle);
		
		if(!r.existsByEmail(user.getAttribute("email"))) {
			r.save(User.createGoogleUser(user.getAttribute("name"), user.getAttribute("email"), user.getAttribute("picture")));
		} 
		
		return js.generateToken(
				org.springframework.security.core.userdetails.User.withUsername(user.getAttribute("email"))
				.password("")
				.authorities("USER")
				.build());
	}

	@Override
	public String registerGoogleUsado(String idToken) {
		try {
			GoogleIdToken tokenGoogle = v.verify(idToken);
			
			if(tokenGoogle == null) {
				throw new IllegalArgumentException("Token de google invalido");
			}
			
			GoogleIdToken.Payload payload = tokenGoogle.getPayload();
            String email = payload.getEmail();
            String name = (String) payload.get("name");
            String picture = (String) payload.get("picture");
            
            if(!r.existsByEmail(email)) {
            	r.save(User.createGoogleUser(name, email, picture));
            }
            
            return js.generateToken(
                    org.springframework.security.core.userdetails.User
                        .withUsername(email)
                        .password("")
                        .authorities("USER")
                        .build());
            
		} catch(Exception e) {
			throw new IllegalArgumentException("Token de google invalido", e);
		}
	}
}
