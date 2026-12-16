package com.lmspos.lms.features.signin;

import com.lmspos.lms.repository.dto.User;
import com.lmspos.lms.services.AuthService;
import com.lmspos.lms.util.Session;

public class SigninModel {
    private final AuthService authService = new AuthService();

    /** Returns null when login worked (and remembers the user), otherwise the error message. */
    public String login(String email, String password) {
        User user = authService.findByEmail(email);
        String problem = authService.loginProblem(user, password);
        if (problem == null) Session.login(user);
        return problem;
    }
}
