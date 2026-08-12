package org.example.eleraninga001m1.feature.auth;

import org.example.eleraninga001m1.feature.auth.dto.RegisterRequest;
import org.example.eleraninga001m1.feature.auth.dto.RegisterResponse;

public interface AuthService {
    RegisterResponse register(RegisterRequest registerRequest);
}
