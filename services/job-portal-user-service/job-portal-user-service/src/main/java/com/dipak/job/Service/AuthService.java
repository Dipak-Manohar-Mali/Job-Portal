package com.dipak.job.Service;

import com.dipak.job.payload.AuthResponse;

public interface AuthService {

    AuthResponse signup(SignupRequest req);

    AuthResponse login(LoginRequest req);
}
