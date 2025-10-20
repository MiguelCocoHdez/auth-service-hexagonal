package com.motorlens.auth.infraestructure.persistance;


import java.time.LocalDateTime;

import com.motorlens.auth.domain.model.AuthProvider;
import com.motorlens.auth.domain.model.Role;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter

@AllArgsConstructor
@NoArgsConstructor

@Entity
@Table(name = "users")
public class UserEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private String username;
    private String email;
    private String password;
    
    @Enumerated(EnumType.STRING)
    private Role rol;
    
    @Enumerated(EnumType.STRING)
    private AuthProvider authProvider;
    
    private String profileImageUrl;
    private boolean enabled;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
