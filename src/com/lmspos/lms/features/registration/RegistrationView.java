package com.lmspos.lms.features.registration;

import com.lmspos.lms.repository.dto.User;
import com.lmspos.lms.util.InputHelper;

public class RegistrationView {
    private final RegistrationModel model = new RegistrationModel();

    public void getRegistrationDetails() {
        System.out.println("Register as:\n1. Student\n2. Instructor (needs admin approval)");
        int type = InputHelper.readInt("Enter your choice: ", 1, 2);
        String name = InputHelper.readText("Name: ");
        String email = InputHelper.readText("Email: ");
        String password = InputHelper.readText("Password (min 6 characters): ");
        System.out.println(model.register(name, email, password, type == 1 ? User.STUDENT : User.INSTRUCTOR));
    }
}
