package com.motorlens.auth.application.port.in;

import com.motorlens.auth.application.dto.UserLoginDTO;

public interface LoginUserUseCase {

	String loginUser(UserLoginDTO login);
}
