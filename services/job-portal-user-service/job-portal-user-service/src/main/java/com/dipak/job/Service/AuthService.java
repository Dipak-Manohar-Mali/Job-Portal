package com.dipak.job.Service;

import com.dipak.job.payload.AuthResponse;
import com.dipak.job.payload.LoginRequest;
import com.dipak.job.payload.SignupRequest;

public interface AuthService {

    AuthResponse signup(SignupRequest req) throws Exception;

    AuthResponse login(LoginRequest req) throws Exception;
}
