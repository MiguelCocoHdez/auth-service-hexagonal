package com.motorlens.auth.infraestructure.config;

import java.util.Collections;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.google.api.client.googleapis.auth.oauth2.GoogleIdTokenVerifier;
import com.google.api.client.http.javanet.NetHttpTransport;
import com.google.api.client.json.gson.GsonFactory;

@Configuration
public class GoogleOAuthConfig {

	@Value("${google.client-id}")
	private String clientId;
	
	@Bean
	GoogleIdTokenVerifier googleIdTokenVerifier() {	//Verifica el token que devuelve google con los parametros necesarios para guardar el usuario en base
        return new GoogleIdTokenVerifier.Builder(
                new NetHttpTransport(),
                new GsonFactory())
            .setAudience(Collections.singletonList(clientId))
            .build();
    }
}
