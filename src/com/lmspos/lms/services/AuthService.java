package com.lmspos.lms.services;

import com.lmspos.lms.repository.db.LMSDB;
import com.lmspos.lms.repository.dto.User;
import com.lmspos.lms.util.PasswordUtil;
import java.util.ArrayList;
import java.util.List;

public class AuthService {
    private final LMSDB db = LMSDB.getInstance();

    public User findByEmail(String email) {
        for (User user : db.getUsers()) {
            if (user.email.equalsIgnoreCase(email)) return user;
        }
        return null;
    }

    public User findById(int id) {
        for (User user : db.getUsers()) {
            if (user.id == id) return user;
        }
        return null;
    }

    public String nameOf(int id) {
        User user = findById(id);
        return user == null ? "Unknown" : user.name;
    }

    public List<User> byRole(String role) {
        List<User> list = new ArrayList<>();
        for (User user : db.getUsers()) {
            if (user.role.equals(role)) list.add(user);
        }
        return list;
    }

    public String register(String name, String email, String password, String role) {
        if (!email.matches("[^@ ]+@[^@ ]+\\.[^@ ]+")) return "Please enter a valid email.";
        if (password.length() < 6) return "Password must be at least 6 characters.";
        if (findByEmail(email) != null) return "This email is already registered.";
        String salt = PasswordUtil.newSalt();
        User user = new User(db.nextId("user"), name, email, salt, PasswordUtil.hash(password, salt), role);
        if (role.equals(User.INSTRUCTOR)) user.approved = false;
        db.getUsers().add(user);
        if (role.equals(User.INSTRUCTOR)) {
            new NotificationService().notifyAdmins("New instructor waiting for approval: " + name);
            return "Registration successful! An admin must approve your instructor account before you can login.";
        }
        return "Registration successful! Now choose Login.";
    }

    /** Returns null when the login is allowed, otherwise the reason it is not. */
    public String loginProblem(User user, String password) {
        if (user == null || !PasswordUtil.matches(password, user.salt, user.passwordHash))
            return "Wrong email or password.";
        if (user.rejected) return "Your instructor request was rejected by the admin.";
        if (!user.approved) return "Your instructor account is still waiting for admin approval.";
        if (!user.active) return "Your account is deactivated. Please contact the admin.";
        return null;
    }

    public String changePassword(User user, String oldPassword, String newPassword) {
        if (!PasswordUtil.matches(oldPassword, user.salt, user.passwordHash)) return "Old password is wrong.";
        if (newPassword.length() < 6) return "Password must be at least 6 characters.";
        user.salt = PasswordUtil.newSalt();
        user.passwordHash = PasswordUtil.hash(newPassword, user.salt);
        return "Password changed.";
    }
}
