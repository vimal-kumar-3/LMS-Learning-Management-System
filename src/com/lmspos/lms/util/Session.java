package com.lmspos.lms.util;

import com.lmspos.lms.repository.dto.User;

/** Remembers who is logged in. */
public class Session {
    private static User current;

    public static User get() { return current; }
    public static void login(User user) { current = user; }
    public static void logout() { current = null; }
}
