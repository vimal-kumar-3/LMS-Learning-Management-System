package com.lmspos.lms.repository.dto;

public class User {
    public static final String ADMIN = "ADMIN";
    public static final String INSTRUCTOR = "INSTRUCTOR";
    public static final String STUDENT = "STUDENT";

    public int id;
    public String name;
    public String email;
    public String salt;
    public String passwordHash;
    public String role;
    public String bio = "";
    public boolean active = true;
    public boolean approved = true;
    public boolean rejected = false;

    public User(int id, String name, String email, String salt, String passwordHash, String role) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.salt = salt;
        this.passwordHash = passwordHash;
        this.role = role;
    }

    public String statusText() {
        if (rejected) return "Rejected";
        if (!approved) return "Pending approval";
        return active ? "Active" : "Deactivated";
    }
}
