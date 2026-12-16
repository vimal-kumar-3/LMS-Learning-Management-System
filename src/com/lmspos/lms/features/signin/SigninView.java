package com.lmspos.lms.features.signin;

import com.lmspos.lms.util.InputHelper;
import com.lmspos.lms.util.Session;

public class SigninView {
    private final SigninModel model = new SigninModel();

    /** Returns true if the user logged in. */
    public boolean getSigninDetails() {
        String email = InputHelper.readText("Email: ");
        String password = InputHelper.readText("Password: ");
        String problem = model.login(email, password);
        if (problem != null) {
            System.out.println(problem);
            return false;
        }
        System.out.println("Login successful! Welcome, " + Session.get().name + ".");
        return true;
    }
}
