package com.lmspos.lms.features.registration;

import com.lmspos.lms.services.AuthService;

public class RegistrationModel {
    private final AuthService authService = new AuthService();

    public String register(String name, String email, String password, String role) {
        return authService.register(name, email, password, role);
    }
}
