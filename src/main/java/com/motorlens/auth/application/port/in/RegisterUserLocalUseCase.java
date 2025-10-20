package com.motorlens.auth.application.port.in;

import com.motorlens.auth.application.dto.UserRegisterLocalDTO;

public interface RegisterUserLocalUseCase {

	String registerUser(UserRegisterLocalDTO user);
}
