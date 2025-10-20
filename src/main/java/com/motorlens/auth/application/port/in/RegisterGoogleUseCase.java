package com.motorlens.auth.application.port.in;

import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;

public interface RegisterGoogleUseCase {

	String registerGoogle(OAuth2UserRequest userGoogle);
	
	String registerGoogleUsado(String idToken);
}
