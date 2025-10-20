package com.motorlens.auth.domain.model;

import java.time.LocalDateTime;

import lombok.Getter;

@Getter

public class User {

	private Long id;
	private String username;
    private String email;
    private String password;
    private Role role;
    private AuthProvider provider;
    private String profileImageUrl;
    private boolean enabled;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    private User(Long id, String username, String email, String password, Role role, AuthProvider provider,
			String profileImageUrl, boolean enabled, LocalDateTime createdAt, LocalDateTime updatedAt) {
		super();
		this.id = id;
		this.username = username;
		this.email = email;
		this.password = password;
		this.role = role;
		this.provider = provider;
		this.profileImageUrl = profileImageUrl;
		this.enabled = enabled;
		this.createdAt = createdAt;
		this.updatedAt = updatedAt;
	}
	
    private User(String username, String email, String password, Role role, AuthProvider provider,
			String profileImageUrl, boolean enabled, LocalDateTime createdAt, LocalDateTime updatedAt) {
		super();
		this.username = username;
		this.email = email;
		this.password = password;
		this.role = role;
		this.provider = provider;
		this.profileImageUrl = profileImageUrl;
		this.enabled = enabled;
		this.createdAt = createdAt;
		this.updatedAt = updatedAt;
	}
    
    public static User createLocalUser(String username, String email, String encodedPassword) {	//Factory: Encapsulan la creacion de objetos para no crearlos con new
        return new User(
            username,
            email,
            encodedPassword,
            Role.USER,
            AuthProvider.LOCAL,
            null,
            true,
            LocalDateTime.now(),
            LocalDateTime.now()
        );
    }
    
    public static User createGoogleUser(String username, String email, String profileImageUrl) {
        return new User(
            username,
            email,
            null,
            Role.USER,
            AuthProvider.GOOGLE,
            profileImageUrl,
            true,
            LocalDateTime.now(),
            LocalDateTime.now()
        );
    }
    
    public static User fromEntity(Long id, String username, String email, String password,
            Role role, AuthProvider provider, String profileImageUrl,
            boolean enabled, LocalDateTime createdAt, LocalDateTime updatedAt) {
    	return new User(id, username, email, password, role, provider, profileImageUrl, enabled, createdAt, updatedAt);
    }
    
    public void changePassword(String encodedPassword) {
        if (provider == AuthProvider.GOOGLE) {
            throw new IllegalStateException("Los usuarios de google no pueden cambiar la contraseña local.");
        }
        this.password = encodedPassword;
        this.updatedAt = LocalDateTime.now();
    }

    public void disableAccount() {
        this.enabled = false;
        this.updatedAt = LocalDateTime.now();
    }

    public void enableAccount() {
        this.enabled = true;
        this.updatedAt = LocalDateTime.now();
    }
}
