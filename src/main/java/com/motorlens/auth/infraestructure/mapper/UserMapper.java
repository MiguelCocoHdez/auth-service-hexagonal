package com.motorlens.auth.infraestructure.mapper;

import org.springframework.stereotype.Component;

import com.motorlens.auth.domain.model.User;
import com.motorlens.auth.infraestructure.persistance.UserEntity;

@Component
public class UserMapper {

	   public UserEntity toEntity(User user) {
	        return new UserEntity(
	            user.getId(),
	            user.getUsername(),
	            user.getEmail(),
	            user.getPassword(),
	            user.getRole(),
	            user.getProvider(),
	            user.getProfileImageUrl(),
	            user.isEnabled(),
	            user.getCreatedAt(),
	            user.getUpdatedAt()
	        );
	    }

	    // Convierte de entidad → dominio
	    public User toDomain(UserEntity entity) {
	    	 return User.fromEntity(
	    		        entity.getId(),
	    		        entity.getUsername(),
	    		        entity.getEmail(),
	    		        entity.getPassword(),
	    		        entity.getRol(),
	    		        entity.getAuthProvider(),
	    		        entity.getProfileImageUrl(),
	    		        entity.isEnabled(),
	    		        entity.getCreatedAt(),
	    		        entity.getUpdatedAt()
	    		    );
	    }
}
