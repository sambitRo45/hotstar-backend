package com.hotstar.backend.service;

import com.hotstar.backend.dto.*;

public interface AuthService {

    String register(RegisterRequest request);

    AuthResponse login(AuthRequest request);
}