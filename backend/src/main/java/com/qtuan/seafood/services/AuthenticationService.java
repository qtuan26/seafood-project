package com.qtuan.seafood.services;

import com.qtuan.seafood.dtos.requests.LoginRequest;
import com.qtuan.seafood.dtos.requests.RegisterRequest;
import com.qtuan.seafood.dtos.requests.ResetPassRequest;
import com.qtuan.seafood.dtos.responses.AuthResponse;
import com.qtuan.seafood.dtos.responses.UserResponse;

public interface AuthenticationService {
    UserResponse register(RegisterRequest registerRequest);

    AuthResponse login(LoginRequest loginRequest);

    boolean resetPassword(ResetPassRequest resetPassRequest);



}
