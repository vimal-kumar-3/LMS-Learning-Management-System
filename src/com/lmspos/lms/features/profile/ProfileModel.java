package com.lmspos.lms.features.profile;

import com.lmspos.lms.repository.dto.User;
import com.lmspos.lms.services.AuthService;

public class ProfileModel {
    private final AuthService authService = new AuthService();

    public String changePassword(User user, String oldPassword, String newPassword) {
        return authService.changePassword(user, oldPassword, newPassword);
    }

    public String show(User user) {
        return "\n===== MY PROFILE ====="
                + "\nName  : " + user.name
                + "\nEmail : " + user.email
                + "\nRole  : " + user.role
                + "\nBio   : " + (user.bio.isEmpty() ? "-" : user.bio);
    }
}
